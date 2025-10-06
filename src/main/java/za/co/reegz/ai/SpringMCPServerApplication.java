package za.co.reegz.ai;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class SpringMCPServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringMCPServerApplication.class, args);
        log.info("SpringMCPServerApplication started");
    }

}
