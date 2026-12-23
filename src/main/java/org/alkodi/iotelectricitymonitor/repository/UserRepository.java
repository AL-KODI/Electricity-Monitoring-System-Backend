package org.alkodi.iotelectricitymonitor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.alkodi.iotelectricitymonitor.model.UserModel;

public interface UserRepository extends JpaRepository<UserModel,String>{
}
