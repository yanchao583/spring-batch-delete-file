package com.yc.spring.boot.bctch.batch;

/**
 * @author yanchao
 * @date 2025/11/2 22:41
 */
import com.yc.spring.boot.bctch.entity.FileEntity;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.springframework.batch.item.Chunk;

@Component
public class FileItemWriter implements ItemWriter<FileEntity> {
    private static final Logger LOGGER = LoggerFactory.getLogger(FileItemWriter.class);

    private final FileRepository fileRepository;

    public FileItemWriter(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @Override
    @Transactional
    public void write(Chunk<? extends FileEntity> items) {
        for (FileEntity file : items) {
            String filePath = file.getFilePath();
            Path path = Paths.get(filePath);
            try {
                // 1. 删除物理文件
                if (Files.exists(path)) {
                    Files.delete(path);
                    LOGGER.info("已删除文件: {}" , filePath);
                } else {
                    LOGGER.info("文件不存在，跳过:{} " , filePath);
                }
                // 2. 删除数据库记录（或更新状态）
                fileRepository.deleteById(file.getId());
                // 或者：file.setStatus("DELETED"); fileRepository.save(file);
            } catch (IOException e) {
                LOGGER.error("删除文件失败: {} ,{} , {}" , filePath , " - " , e.getMessage(), e);
            }
        }
    }
}
