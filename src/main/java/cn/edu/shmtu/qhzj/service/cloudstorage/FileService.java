package cn.edu.shmtu.qhzj.service.cloudstorage;

import cn.edu.shmtu.qhzj.pojo.cloudstorage.File;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface FileService extends IService<File> {
    File getByEtagAndUserId(String etag, String userId);
    List<File> getAllFilesByUserId(String userId);
}
