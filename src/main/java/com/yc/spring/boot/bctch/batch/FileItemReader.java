package com.yc.spring.boot.bctch.batch;


import com.yc.spring.boot.bctch.entity.FileEntity;
import org.springframework.batch.item.ItemReader;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
/**
 * @author yanchao
 */
@Component
public class FileItemReader implements ItemReader<FileEntity> {

    private final FileRepository fileRepository;
    private Iterator<FileEntity> iterator;

    public FileItemReader(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @Override
    public FileEntity read() {
        if (iterator == null) {
            LocalDateTime oneYearAgo = LocalDateTime.now().minusMinutes(1);
            List<FileEntity> files = fileRepository.findFilesOlderThanOneYear(oneYearAgo);
            iterator = files.iterator();
        }
        return iterator.hasNext() ? iterator.next() : null;
    }
}
