package com.yc.spring.boot.bctch.batch;

import com.yc.spring.boot.bctch.entity.FileEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;

/**
 * @author yanchao
 * @date 2025/11/2 22:46
 * FileItemProcessor 用于在删除文件前进行验证和预处理。
 * 它实现了 ItemProcessor<FileEntity, FileEntity>：
 *   - 输入类型：FileEntity (从数据库读取)
 *   - 输出类型：FileEntity (传递给 Writer，返回 null 则表示过滤/跳过)
 */
@Component
public class FileItemProcessor implements ItemProcessor<FileEntity, FileEntity> {

    private static final Logger LOGGER = LoggerFactory.getLogger(FileItemProcessor.class);

    /**
     * 处理单个 FileEntity 记录。
     * @param item 从数据库读取的文件记录
     * @return 返回 item 表示继续处理（传递给 Writer）；
     *         返回 null 表示跳过此记录（不删除）；
     *         抛出异常表示处理失败（根据配置决定是跳过还是重试）
     */
    @Override
    public FileEntity process(FileEntity item) {
        LOGGER.debug("开始处理文件记录: ID={}, 文件名={}, 路径={}",
                item.getId(), item.getFileName(), item.getFilePath());

        // 1. 基本验证：检查必要字段是否为空
        if (item.getFilePath() == null || item.getFilePath().trim().isEmpty()) {
            LOGGER.warn("文件记录 ID={} 的 filePath 为空，跳过", item.getId());
            return null; // 返回 null 表示过滤掉这条记录，Writer 不会处理它
        }

        // 2. 验证上传时间是否确实超过一年（双重保险）
        LocalDateTime oneYearAgo = LocalDateTime.now().minusYears(1);
        oneYearAgo = LocalDateTime.now().minusMinutes(1);
        if (item.getUploadTime() != null && item.getUploadTime().isAfter(oneYearAgo)) {
            LOGGER.warn("文件记录 ID={} 的上传时间 {} 未满一年，跳过",
                    item.getId(), item.getUploadTime());
            return null;
        }

        // 3. （可选）检查物理文件是否存在
        Path path = Paths.get(item.getFilePath());
        if (Files.exists(path)) {
            // 可以进一步检查文件是否可读、是否为普通文件等
            if (!Files.isRegularFile(path)) {
                LOGGER.warn("路径 {} 不是普通文件（可能是目录或符号链接），跳过", item.getFilePath());
                return null;
            }
            LOGGER.info("待删除文件存在: {}", item.getFilePath());
        } else {
            LOGGER.warn("待删除文件不存在: {}，可能已被手动删除", item.getFilePath());
            // 文件不存在，但数据库记录还在。可以选择：
            // a) 返回 null -> 跳过，这条记录不会被 Writer 处理，也不会从数据库删除。
            // b) 返回 item -> 继续，让 Writer 尝试删除（会失败），但 Writer 中配置了 skip(IOException.class) 可以跳过。
            // 这里选择 a) 返回 null，并在后面删除数据库记录（见下方改进方案）
            return null;
        }

        // 4. （可选）添加业务规则，例如：某些关键文件不能删除
        // if (item.getFileName().startsWith("IMPORTANT_")) {
        //     log.warn("文件 {} 被标记为重要，禁止删除", item.getFileName());
        //     return null;
        // }

        // 所有检查通过，返回 item，表示可以安全地传递给 Writer 进行删除
        LOGGER.debug("文件记录 ID={} 通过所有检查，准备删除", item.getId());
        return item;
    }
}
