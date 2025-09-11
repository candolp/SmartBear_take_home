package com.andela.smartbear.candolp.spoken_time.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/time")
class time_read {

    @GetMapping("/ping")
    public String ping() {
        return "Service is up and running!";
    }

}
