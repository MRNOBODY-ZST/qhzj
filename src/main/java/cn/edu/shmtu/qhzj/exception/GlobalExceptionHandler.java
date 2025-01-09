package cn.edu.shmtu.qhzj.exception;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.jdbc.Null;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Null exceptionHandler(Exception e) {
        log.error(e.getMessage());
        return null;
    }

}
