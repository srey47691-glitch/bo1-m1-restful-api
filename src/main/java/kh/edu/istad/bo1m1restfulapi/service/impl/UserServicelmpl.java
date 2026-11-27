package kh.edu.istad.bo1m1restfulapi.service.impl;


import kh.edu.istad.bo1m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.bo1m1restfulapi.dto.UserResponse;
import kh.edu.istad.bo1m1restfulapi.repository.UserRepository;
import kh.edu.istad.bo1m1restfulapi.service.UserService;
import kh.edu.istad.bo1m1restfulapi.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.aot.AbstractAotProcessor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j

    private final UserRepository userRepository;

    @Override
    public void deletById(UUID id) {



    }


    @Override
    public UserResponse create(UserCreateRequest userCreateRequest){

        User user = new User();
        user.setFullName(userCreateRequest.fullName());
        user.setUsername(userCreateRequest.username());
        user.setPassword(userCreateRequest.password());
        user.setIsActive(true);


        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId());//@slf4j
        return UserResponse.builder()
                .id(savedUser.getId())
                .fullname(savedUser.getFullName())
                .isActive(savedUser.getIsActive())
                .build();

        //4. Map data from domain nodel to dto

    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .fullname(user.getFullName())
                        .isActive(user.getIsActive())
                        .build())
                .toList();
    }
    @Override
    public UserResponse getById(Integer id) {
        return userRepository.findById(id)
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .fullname(user.getFullName())
                        .isActive(user.getIsActive())
                        .build())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"));
    }

}

