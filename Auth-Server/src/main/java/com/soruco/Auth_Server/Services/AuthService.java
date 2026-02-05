package com.soruco.Auth_Server.Services;

import com.soruco.Auth_Server.DTOs.Request.LoginRequest;
import com.soruco.Auth_Server.DTOs.Request.UserRegistrationRequest;
import com.soruco.Auth_Server.DTOs.Response.LoginResponse;
import com.soruco.Auth_Server.DTOs.Response.UserResponse;
import com.soruco.Auth_Server.Entities.UserEntity;
import com.soruco.Auth_Server.Mappers.UserMapper;
import com.soruco.Auth_Server.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,UserMapper userMapper,BCryptPasswordEncoder passwordEncoder,JwtService jwtService){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponse register(UserRegistrationRequest userRegistrationRequest){
        UserEntity userEntity = userMapper.toEntity(userRegistrationRequest);
        userEntity.setPassword(passwordEncoder.encode(userRegistrationRequest.getPassword()));

        return userMapper.toResponse(userRepository.save(userEntity));
    }

    public LoginResponse login(LoginRequest loginRequest){
        UserEntity userEntity = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));

        if(!passwordEncoder.matches(loginRequest.getPassword(), userEntity.getPassword())){
            throw new RuntimeException("Credenciales inválidas");
        }
        String token = jwtService.generateToken(userEntity);
        return new LoginResponse(token, userEntity.getUsername(), "Ingreso exitoso");
    }
}
