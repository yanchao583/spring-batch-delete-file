package com.yc.spring.boot.bctch.batch;

import com.yc.spring.boot.bctch.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface FileRepository extends JpaRepository<FileEntity, Long> {
    // 查询一年前的所有文件
    @Query("SELECT f FROM FileEntity f WHERE f.uploadTime <= :oneYearAgo ")
    List<FileEntity> findFilesOlderThanOneYear(@Param("oneYearAgo") LocalDateTime oneYearAgo);
}
