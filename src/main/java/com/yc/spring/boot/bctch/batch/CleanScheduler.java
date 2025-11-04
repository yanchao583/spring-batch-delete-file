package com.yc.spring.boot.bctch.batch;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


/**
 * @author yanchao
 * @date 2025/11/2 22:42
 */
@Component
@EnableScheduling // 启用定时任务
public class CleanScheduler {
    private static final Logger LOGGER = LoggerFactory.getLogger(CleanScheduler.class);

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job cleanupFileJob; // 注入 Batch Job

    /**
     * 每月1号凌晨3点执行清理任务
     */
    @Scheduled(cron = "0 */2 * * * ?") // 或者 "0 0 3 * * ?" 每天执行（测试用）
    public void runFileCleanupJob() {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("runTime", System.currentTimeMillis())
                    .toJobParameters();
            var execution = jobLauncher.run(cleanupFileJob, jobParameters);
            LOGGER.info("清理作业执行完成，状态: {}" , execution.getStatus());
        } catch (Exception e) {
            LOGGER.error("执行清理作业失败: {}" , e.getMessage(), e);
            e.printStackTrace();
        }
    }
}