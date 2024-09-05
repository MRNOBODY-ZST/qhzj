package cn.edu.shmtu.qhzj;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
@MapperScan("cn.edu.shmtu.qhzj.mapper")
public class QhzjApplication {

    public static void main(String[] args) {
        SpringApplication.run(QhzjApplication.class, args);
        log.info("Hello World!");
    }

}
