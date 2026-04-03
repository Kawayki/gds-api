package com.csg.gds.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.csg.gds.entity.WorkMasterPlanDays;
import com.csg.gds.entity.VWorkPlan;
import com.csg.gds.enums.TaskCoefficient;
import com.csg.gds.mapper.WorkMasterPlanDaysMap;
import com.csg.api.support.base.BaseService;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WorkMasterPlanDaysService extends BaseService<WorkMasterPlanDaysMap, WorkMasterPlanDays, Integer> {

    private static final Logger log = LoggerFactory.getLogger(WorkMasterPlanDaysService.class);

    @Autowired
    private VWorkPlanService vWorkPlanService;

    /**
     * 分页查询并计算饱和度
     */
    @Override
    public PageData<WorkMasterPlanDays> selectPage(Wrapper<WorkMasterPlanDays> wrapper, PageParam pageParam) {
        PageData<WorkMasterPlanDays> pageData = super.selectPage(wrapper, pageParam);
        
        if (pageData.getList() != null && !pageData.getList().isEmpty()) {
            calculateSaturation(pageData.getList());
        }
        
        return pageData;
    }

    /**
     * 批量计算饱和度
     * 
     * 核心思路：数据库数据是死的，按相对位置（第1天~第7天）映射
     * - 查询每个责任人的所有任务，按PLAN_START_TIME排序
     * - 取最早的前7个不同日期，分别对应 saturation1~saturation7
     */
    private void calculateSaturation(List<WorkMasterPlanDays> masterPlanList) {
        if (masterPlanList == null || masterPlanList.isEmpty()) {
            return;
        }

        // 获取所有责任人名称
        List<String> masterNames = masterPlanList.stream()
                .map(WorkMasterPlanDays::getMasterName)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        if (masterNames.isEmpty()) {
            return;
        }

        // 查询责任人的所有任务，按时间排序
        LambdaQueryWrapper<VWorkPlan> planWrapper = new LambdaQueryWrapper<>();
        planWrapper.in(VWorkPlan::getWorkMasterUname, masterNames)
                .isNotNull(VWorkPlan::getPlanStartTime)
                .isNotNull(VWorkPlan::getTaskType)
                .orderByAsc(VWorkPlan::getPlanStartTime);
        
        List<VWorkPlan> workPlans = vWorkPlanService.list(planWrapper);

        log.info("=== 饱和度计算调试 ===");
        log.info("查询责任人数量: {}", masterNames.size());
        log.info("查到任务记录总数: {}", workPlans.size());

        // 按责任人分组
        Map<String, List<VWorkPlan>> plansByMaster = workPlans.stream()
                .filter(p -> p.getWorkMasterUname() != null)
                .collect(Collectors.groupingBy(VWorkPlan::getWorkMasterUname));

        // 填充饱和度数据
        for (WorkMasterPlanDays masterPlan : masterPlanList) {
            String masterName = masterPlan.getMasterName();
            List<VWorkPlan> masterPlans = plansByMaster.get(masterName);
            
            // 按日期分组并计算每天的饱和度系数（保持插入顺序）
            LinkedHashMap<LocalDate, Double> dailySaturationByDate = new LinkedHashMap<>();
            
            if (masterPlans != null) {
                for (VWorkPlan plan : masterPlans) {
                    if (plan.getPlanStartTime() == null) continue;
                    
                    LocalDate workDate = plan.getPlanStartTime().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();
                    double coefficient = TaskCoefficient.getCoefficient(plan.getTaskType());
                    dailySaturationByDate.merge(workDate, coefficient, Double::sum);
                }
            }
            
            // 取前7天，按相对位置映射到 saturation1~7
            Double[] saturations = new Double[7];
            int idx = 0;
            double totalSaturation = 0.0;
            
            StringBuilder sb = new StringBuilder();
            sb.append(masterName).append(": ");
            
            for (Map.Entry<LocalDate, Double> entry : dailySaturationByDate.entrySet()) {
                if (idx >= 7) break;
                saturations[idx] = entry.getValue();
                totalSaturation += entry.getValue();
                sb.append("Day").append(idx + 1).append("(").append(entry.getKey())
                  .append(")").append("=").append(entry.getValue()).append(" ");
                idx++;
            }
            while (idx < 7) {
                saturations[idx++] = 0.0;
            }
            log.info(sb.toString());

            masterPlan.setSaturation1(saturations[0]);
            masterPlan.setSaturation2(saturations[1]);
            masterPlan.setSaturation3(saturations[2]);
            masterPlan.setSaturation4(saturations[3]);
            masterPlan.setSaturation5(saturations[4]);
            masterPlan.setSaturation6(saturations[5]);
            masterPlan.setSaturation7(saturations[6]);

            // 计算七日日均饱和度
            double dailyAvgSaturation = totalSaturation / 7.0;
            masterPlan.setDailyAvgSaturation(Math.round(dailyAvgSaturation * 1000.0) / 1000.0);

            // 计算连续作业天数
            masterPlan.setContinuousDays(calculateContinuousDays(masterPlan));

            // 判断评价结论
            masterPlan.setEvaluation(dailyAvgSaturation >= 1.0 ? "unqualified" : "qualified");
        }
    }

    /**
     * 计算连续作业天数
     */
    private Integer calculateContinuousDays(WorkMasterPlanDays masterPlan) {
        Integer[] dayCounts = {
            masterPlan.getDay1(),
            masterPlan.getDay2(),
            masterPlan.getDay3(),
            masterPlan.getDay4(),
            masterPlan.getDay5(),
            masterPlan.getDay6(),
            masterPlan.getDay7()
        };

        int maxContinuous = 0;
        int currentContinuous = 0;

        for (Integer dayCount : dayCounts) {
            if (dayCount != null && dayCount > 0) {
                currentContinuous++;
                maxContinuous = Math.max(maxContinuous, currentContinuous);
            } else {
                currentContinuous = 0;
            }
        }

        return maxContinuous;
    }
}