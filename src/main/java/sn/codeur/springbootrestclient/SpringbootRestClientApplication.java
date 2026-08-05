package sn.codeur.springbootrestclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "sn.codeur.springbootrestclient.client")
public class SpringbootRestClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootRestClientApplication.class, args);
    }

}
