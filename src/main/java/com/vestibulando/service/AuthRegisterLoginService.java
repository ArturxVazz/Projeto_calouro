package com.vestibulando.service;


import com.vestibulando.dto.UserDto;
import com.vestibulando.entity.UserEntity;
import com.vestibulando.exception.UserException;
import com.vestibulando.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthRegisterLoginService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void RegisterUser (UserDto userDto){
        if (userRepository.findByemail(userDto.getEmail()).isPresent()){
            throw new UserException("Esse email ja foi cadastrado");
        }

        if(!userDto.getPassword().equals(userDto.getConfirmPassword())){
            throw new UserException("As Senhas digitadas não conferem");
        }


        UserEntity user = UserEntity.builder()
                .name(userDto.getName())
                .email(userDto.getEmail())
                .password(passwordEncoder.encode(userDto.getPassword()))
                .build();


        userRepository.save(user);

    }

    public UserEntity LoginUser (UserDto userDto){
        UserEntity user = userRepository.findByemail(userDto.getEmail())
                .orElseThrow(() -> new UserException("Usuario não encontrado"));

        if(!passwordEncoder.matches(userDto.getPassword(), user.getPassword())){
            throw new UserException("Senha incorreta");
        }

        return user;
    }







}
