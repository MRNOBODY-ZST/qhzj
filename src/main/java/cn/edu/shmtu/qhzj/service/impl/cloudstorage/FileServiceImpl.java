package cn.edu.shmtu.qhzj.service.impl.cloudstorage;

import cn.edu.shmtu.qhzj.mapper.cloudstorage.FileMapper;
import cn.edu.shmtu.qhzj.pojo.cloudstorage.File;
import cn.edu.shmtu.qhzj.service.cloudstorage.FileService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, File> implements FileService {
    @Override
    public File getByEtagAndUserId(String etag, String userId) {
        return this.getOne(new QueryWrapper<File>()
                .eq("etag", etag)
                .and(wrapper -> wrapper
                        .eq("user_id", userId)
                        .or()
                        .eq("user_id", "0"))
                .last("LIMIT 1"));
    }
    @Override
    public List<File> getAllFilesByUserId(String userId) {
        QueryWrapper<File> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        return this.list(queryWrapper);
    }
}
