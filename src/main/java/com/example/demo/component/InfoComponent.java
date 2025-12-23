package com.example.demo.component;

import org.springframework.stereotype.Component;

@Component
public class InfoComponent {
    public String getInfo(){
        return "я метод getInfo был вызван из info component";
    }
}
