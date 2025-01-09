package cn.edu.shmtu.qhzj.exception;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // @ExceptionHandler(Exception.class)
    // public Response<Void> exceptionHandler(Exception e) {
    //     return Response.error(ResponseCode.ERROR, e.getMessage());
    // }

    // @ExceptionHandler(NoResourceFoundException.class)
    // public Response<String> handleNoResourceFoundException(NoResourceFoundException e) {
    //     return Response.error(ResponseCode.NOT_FOUND,"Requested Resource Not Found: "+e.getMessage());
    // }

}
