package org.alkodi.iotelectricitymonitor.service;

import org.alkodi.iotelectricitymonitor.dto.LogInRequestDTO;
import org.alkodi.iotelectricitymonitor.dto.UserRegisterRequestDTO;
import org.alkodi.iotelectricitymonitor.model.UserModel;
import org.alkodi.iotelectricitymonitor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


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

    public Map<String, Object> userLogin(LogInRequestDTO request){
        Optional<UserModel> user = Optional.of(userRepository.findById(request.getUserId())
                .orElseThrow(() -> new BadCredentialsException("Invalid UserId")));

        if(!user.get().isActive() || !passwordEncoder.matches(request.getPassword(),user.get().getPassword())){
            throw new BadCredentialsException("Invalid Password");
        }


        Map<String, Object> response = new HashMap<>();
        response.put("role",user.get().getRole());
        response.put("user_id",user.get().getUserId());
        return response;


    }
}
