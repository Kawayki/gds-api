package com.csg.gds.enums;

import java.util.HashMap;
import java.util.Map;

/**
 * 任务类型饱和度系数
 */
public enum TaskCoefficient {

    PATROL("巡视", 0.2),
    ACCEPTANCE("验收", 0.2),
    FAULT_HANDLING("故障处理", 0.4),
    PROJECT_MANAGEMENT("工程管理", 0.3),
    INSTALL_REPLACE("安装、更换作业", 0.375),
    PRE_TEST("预试", 0.3),
    REGULAR_INSPECTION("定检", 0.375),
    DEFECT_ELIMINATION("消缺", 0.375),
    MAINTENANCE("检修", 0.375),
    LIVE_WORK("带电", 0.25),
    TOOL_TEST("工器具试验", 0.2),
    COORDINATION("配合(生产)", 0.2),
    OTHERS("其他(生产)", 0.2),
    TEAM_MANAGEMENT("班务管理", 0.2),
    TECH_TRAINING("技术培训", 0.2),
    SAFETY_ACTIVITY("安全活动", 0.2),
    WORK_MANAGEMENT("作业管理", 0.2),
    PERFORMANCE_MANAGEMENT("绩效管理", 0.2),
    DRAWING_MANAGEMENT("图纸资料管理", 0.2);

    private final String taskType;
    private final double coefficient;

    private static final Map<String, Double> COEFFICIENT_MAP = new HashMap<>();

    static {
        for (TaskCoefficient tc : values()) {
            COEFFICIENT_MAP.put(tc.taskType, tc.coefficient);
        }
    }

    TaskCoefficient(String taskType, double coefficient) {
        this.taskType = taskType;
        this.coefficient = coefficient;
    }

    public String getTaskType() {
        return taskType;
    }

    public double getCoefficient() {
        return coefficient;
    }

    /**
     * 根据任务类型获取系数，未找到时返回默认值0.2
     */
    public static double getCoefficient(String taskType) {
        return COEFFICIENT_MAP.getOrDefault(taskType, 0.2);
    }
}