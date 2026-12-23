package org.alkodi.iotelectricitymonitor.service;

import org.alkodi.iotelectricitymonitor.dto.UserRegisterRequestDTO;
import org.alkodi.iotelectricitymonitor.model.UserModel;
import org.alkodi.iotelectricitymonitor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    public boolean userRegister(UserRegisterRequestDTO request){
        UserModel user = new UserModel();
        user.setUserId(request.getUserId());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setNic(request.getNic());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setPhnNo(request.getPhnNo());
        user.setRegisterDate(LocalDate.now());
        user.setActive(true);
        userRepository.save(user);
        return true;
    }
}
