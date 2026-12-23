package org.alkodi.iotelectricitymonitor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/testapi")
public class test1 {
    @GetMapping("/test1")
    public int test(@RequestParam int x){
        return x*78;
    }
}
