package org.alkodi.iotelectricitymonitor.controller;


import org.alkodi.iotelectricitymonitor.dto.UserRegisterRequestDTO;
import org.alkodi.iotelectricitymonitor.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterRequestDTO request){
        try{
            Map<String, Object> responseMap = new HashMap<>();
            userService.userRegister(request);
            responseMap.put("success",true);
            responseMap.put("message","User register Successful");
            return ResponseEntity.ok(responseMap);
        }catch(Exception e){
            Map<String, Object> responseMap = new HashMap<>();
            responseMap.put("success",false);
            responseMap.put("message","User register Unsuccessful due to"+e.getMessage());
            return ResponseEntity.badRequest().body(responseMap);
        }
    }
}
