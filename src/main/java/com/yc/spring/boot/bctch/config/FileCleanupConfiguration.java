package com.yc.spring.boot.bctch.config;

/**
 * @author yanchao
 * @date 2025/11/2 22:37
 */
import com.yc.spring.boot.bctch.batch.FileItemReader;
import com.yc.spring.boot.bctch.batch.FileItemWriter;
import com.yc.spring.boot.bctch.batch.FileRepository;
import com.yc.spring.boot.bctch.entity.FileEntity;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;


import java.io.IOException;


@Configuration
@EnableBatchProcessing // 启用 Spring Batch
public class FileCleanupConfiguration {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    public FileCleanupConfiguration(JobRepository jobRepository,
                                    PlatformTransactionManager transactionManager) {
        this.jobRepository = jobRepository;
        this.transactionManager = transactionManager;
    }

    // ==================== Step 1: 读取一年前的文件记录 ====================
    @Bean
    public ItemReader<FileEntity> fileItemReader(FileRepository fileRepository) {
        return new FileItemReader(fileRepository);
    }

    // ==================== Step 2: 处理器（可选，可用于验证、日志等） ====================
    @Bean
    public ItemProcessor<FileEntity, FileEntity> fileItemProcessor() {
        return item -> {
            System.out.println("正在处理文件: " + item.getFileName() + " (" + item.getFilePath() + ")");
            // 可以添加额外逻辑，比如检查文件是否存在
            return item; // 返回原对象，传递给 Writer
        };
    }

    // ==================== Step 3: 删除文件和数据库记录 ====================
    @Bean
    public ItemWriter<FileEntity> fileItemWriter(FileRepository fileRepository) {
        return new FileItemWriter(fileRepository);
    }

    // ==================== Step 定义 ====================
    @Bean
    public Step cleanupFileStep(
            ItemReader<FileEntity> fileItemReader,
            ItemProcessor<FileEntity, FileEntity> fileItemProcessor,
            ItemWriter<FileEntity> fileItemWriter) {

        return new StepBuilder("cleanupFileStep", jobRepository)
                .<FileEntity, FileEntity>chunk(100, transactionManager)
                .reader(fileItemReader)
                .processor(fileItemProcessor)
                .writer(fileItemWriter)
                .faultTolerant()
                .skip(IOException.class).skipLimit(10)
                .retry(Exception.class).retryLimit(3)
                .build();
    }

    // ==================== Job 定义 ====================
    @Bean
    public Job cleanupFileJob(Step cleanupFileStep) {
        return new JobBuilder("cleanupFileJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(cleanupFileStep)
                .build();
    }

}
