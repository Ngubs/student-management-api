package com.ngubs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication(scanBasePackages = {"com.ngubs.services", "com.ngubs.controllers"})
@RestController
@EntityScan("com.ngubs.models")
public class SpringApiProjApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringApiProjApplication.class, args);
    }

    @GetMapping
    public String helloWorld(){ return "Hi I am alive!";}

}
