package cn.edu.shmtu.qhzj.controller.cloudstorage;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.cloudstorage.File;
import cn.edu.shmtu.qhzj.service.cloudstorage.FileService;
import cn.edu.shmtu.qhzj.utils.MinioUtils;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@Slf4j
@RestController
@RequestMapping("/api/cloudStorage")
public class FileController {
    public FileService fileService;
    public MinioUtils minioUtils;

    @Autowired
    public FileController(FileService fileService, MinioUtils minioUtils) {
        this.fileService = fileService;
        this.minioUtils = minioUtils;
    }

    @GetMapping
    public Response<File> getFile(@RequestParam("id") String id) {
        File file = fileService.getById(id);
        if (Objects.equals(file.getUserId(), ThreadUtils.getUserId())) {
            return Response.success(ResponseCode.SUCCESS, "success", file);
        } else {
            return Response.error(ResponseCode.FORBIDDEN, "Access Denied");
        }
    }

    @GetMapping("/all")
    public Response<List<File>> getAllFile() {
        List<File> userFiles = fileService.getAllFilesByUserId(ThreadUtils.getUserId());
        return Response.success(ResponseCode.SUCCESS,"success",userFiles);
    }

    @PostMapping("/upload")
    public Response<File> uploadFile(@RequestParam("file") MultipartFile multipartFile,@RequestParam("public") String isPublic) throws Exception {
        String objectName = multipartFile.getOriginalFilename();
        File file = minioUtils.uploadFile(objectName, multipartFile);
        if (isPublic.equals("true")) {
            file.setUserId("0");
        }
        fileService.save(file);
        return Response.success(ResponseCode.SUCCESS, "success", file);
    }

    @GetMapping("/download")
    public Response<String> downloadFile(@RequestParam String etag) {
        try {
            String userId = ThreadUtils.getUserId();
            File userFile = fileService.getByEtagAndUserId(etag, userId);
            if (userFile == null) {
                return Response.error(ResponseCode.FORBIDDEN, "Access Denied");
            }
            String downloadUrl = minioUtils.generatePresignedUrl(userFile.getBucketName(), userFile.getObjectName());
            return Response.success(ResponseCode.SUCCESS, "success", downloadUrl);
        } catch (Exception e) {
            log.error("Error Generating Download URL: ", e);
            return Response.error(ResponseCode.INTERNAL_SERVER_ERROR, "Error Generating Download URL");
        }
    }
}
