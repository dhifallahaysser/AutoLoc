package tn.esprit.aysserdhifallah4emiot3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableScheduling
public class Aysserdhifallah4emiot3Application {

    public static void main(String[] args) {
        SpringApplication.run(Aysserdhifallah4emiot3Application.class, args);
    }

}
