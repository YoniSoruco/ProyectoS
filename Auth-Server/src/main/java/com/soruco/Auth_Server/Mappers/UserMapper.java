package com.soruco.Auth_Server.Mappers;

import com.soruco.Auth_Server.DTOs.Request.UserRegistrationRequest;
import com.soruco.Auth_Server.DTOs.Response.UserResponse;
import com.soruco.Auth_Server.Entities.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity toEntity(UserRegistrationRequest userRegistrationRequest){
        if (userRegistrationRequest == null) return null;

        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(userRegistrationRequest.getUsername());
        userEntity.setEmail(userRegistrationRequest.getEmail());
        return userEntity;
    }

    public UserResponse toResponse(UserEntity userEntity){
        if (userEntity == null)return null;
        return  new UserResponse(userEntity.getId(), userEntity.getUsername(), userEntity.getEmail(), "Registro exitoso");
    }
}
