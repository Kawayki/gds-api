package com.csg.api.schedule;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.config.CronTask;
import org.springframework.scheduling.config.ScheduledTask;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class ElinkMsgListener implements SchedulingConfigurer {

    private ScheduledTaskRegistrar registrar;

    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        // 创建一个线程池任务调度器
//        ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
//        taskScheduler.setPoolSize(5); // 设置线程池大小
//        taskScheduler.setThreadNamePrefix("elink-msg-task"); // 设置线程名称前缀
//        taskScheduler.initialize(); // 初始化任务调度器
//        taskRegistrar.setTaskScheduler(taskScheduler);
//        registrar = taskRegistrar;

    }


    public void addCronTask(int id, Runnable runnable, String cron) {
        ScheduledTask task = registrar.scheduleCronTask(new CronTask(runnable, cron));
        assert task != null;
        task.cancel(false);
    }
}
