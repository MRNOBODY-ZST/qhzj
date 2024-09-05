package cn.edu.shmtu.qhzj.exception;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Response<Void> exceptionHandler(Exception e) {
        log.error(e.getMessage(), e);
        return Response.error(ResponseCode.ERROR, e.getMessage());
    }

}
