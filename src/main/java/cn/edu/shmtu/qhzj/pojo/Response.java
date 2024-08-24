package cn.edu.shmtu.qhzj.pojo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class Response<T> {
    private Integer code;
    private String message;
    private T data;
    private Long timestamp;

    public static <E> Response<E> success() {
        return new Response<>(0,"success",null,System.currentTimeMillis());
    }

    public static <E> Response<E> success(E data) {
        return new Response<>(0,"success",data,System.currentTimeMillis());
    }

    public static <E> Response<E> error(Integer code, String message, E data) {
        return new Response<>(code,message,data,System.currentTimeMillis());
    }

}
