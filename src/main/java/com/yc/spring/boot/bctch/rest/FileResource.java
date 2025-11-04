package com.yc.spring.boot.bctch.rest;

import com.yc.spring.boot.bctch.batch.FileRepository;
import com.yc.spring.boot.bctch.entity.FileEntity;
import com.yc.spring.boot.bctch.utils.DataResult;
import com.yc.spring.boot.bctch.utils.Result;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;

/**
 * @author yanchao
 */
@Path("/files")
public class FileResource {
    private static final Logger LOGGER = LoggerFactory.getLogger(FileResource.class);

    @Autowired
    private FileRepository fileRepository;

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    public Result create(
            @FormDataParam("file") InputStream fileInputStream,
            @FormDataParam("file") FormDataContentDisposition fileDetail) {

        try {
            if (fileInputStream == null || fileDetail == null) {
                return DataResult.desc("文件不能为空");
            }
            String fileName = fileDetail.getFileName();
            String uploadPath = "/Users/yanchao/upload/" + fileName;
            FileEntity fileEntity = new FileEntity();
            fileEntity.setFileName(fileName);
            fileEntity.setFilePath(uploadPath);
            fileEntity.setUploadTime(LocalDateTime.now());
            fileRepository.save(fileEntity);
            // 保存文件到服务器
            saveFile(fileInputStream, uploadPath);
            LOGGER.info("文件上传成功: {}", fileName);
            return DataResult.desc("文件上传成功: " + fileName);
        } catch (Exception e) {
            LOGGER.error("文件上传失败", e);
            return DataResult.desc("文件上传失败: " + e.getMessage());
        }
    }

    private void saveFile(InputStream uploadedInputStream, String serverLocation) throws IOException {
        try (FileOutputStream out = new FileOutputStream(serverLocation)) {
            byte[] buffer = new byte[1024];
            int read;
            while ((read = uploadedInputStream.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
        }
    }
}