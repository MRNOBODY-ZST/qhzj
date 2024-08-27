package cn.edu.shmtu.qhzj;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.edu.shmtu.qhzj.mapper")
public class QhzjApplication {

	public static void main(String[] args) {
		SpringApplication.run(QhzjApplication.class, args);
		System.out.println("Hello");
	}

}
