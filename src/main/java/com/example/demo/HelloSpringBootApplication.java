package com.example.demo;

import com.example.demo.component.InfoComponent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class HelloSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloSpringBootApplication.class, args);
	}

}

@RestController
class HelloController {

    private final InfoComponent infoComponent;

    @Autowired
    public HelloController(InfoComponent infoComponent) {
        this.infoComponent = infoComponent;
    }

    // Этот метод сработает тогда, когда от сайта придет http://localhost:3000/
    @GetMapping("/")
    public String hello() {
        return "Hello World!";
    }

    // Этот метод сработает тогда, когда от сайта придет http://localhost:3000/info
    @GetMapping("/info")
    public String info(){
        return infoComponent.getInfo();
    }
}

