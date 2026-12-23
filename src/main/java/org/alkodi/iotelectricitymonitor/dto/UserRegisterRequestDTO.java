package org.alkodi.iotelectricitymonitor.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UserRegisterRequestDTO {
    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("password")
    private String password;

    @JsonProperty("nic")
    private String nic;

    @JsonProperty("email")
    private String email;

    @JsonProperty("role")
    private String role;

    @JsonProperty("phn_no")
    private String phnNo;

    @JsonProperty("register_date")
    private LocalDate registerDate;

}
