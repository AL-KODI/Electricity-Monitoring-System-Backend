package org.alkodi.iotelectricitymonitor.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LogInRequestDTO {
    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("password")
    private String password;
}
