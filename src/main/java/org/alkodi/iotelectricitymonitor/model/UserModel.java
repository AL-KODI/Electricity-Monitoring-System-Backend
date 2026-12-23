package org.alkodi.iotelectricitymonitor.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "user_details")
public class UserModel {

    @Id
    @Column(name = "user_id", length = 30)
    private String userId;

    @Column(name = "password", length = 100)
    private String password;

    @Column(name = "nic", length = 30)
    private String nic;

    @Column(name = "email", length = 30)
    private String email;

    @Column(name = "role", length = 20)
    private String role;

    @Column(name = "phn_no", length = 20)
    private String phnNo;

    @Column(name = "register_date")
    private LocalDate registerDate;

    @Column(name = "active")
    private boolean active;

}
