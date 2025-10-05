package net.example.joural.controlleer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HeathCheck {

    @GetMapping("/heath-check")
    public  String HealthCheck(){
        return "OK";
    }
}
