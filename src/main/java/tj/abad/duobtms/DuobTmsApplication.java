package tj.abad.duobtms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DuobTmsApplication {
    public static void main(String[] args) {
        SpringApplication.run(DuobTmsApplication.class, args);
    }
}
