package cn.edu.shmtu.qhzj.service.rag;



import cn.edu.shmtu.qhzj.enumerate.RegexPattern;
import cn.edu.shmtu.qhzj.pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;



public interface ChatService {
    String chat(String question);

    String query(String question);
}
