package kh.edu.istad.bo1m1restfulapi.service.impl;

import kh.edu.istad.bo1m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.bo1m1restfulapi.dto.UserResponse;
import kh.edu.istad.bo1m1restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.bo1m1restfulapi.mapper.UserMapper;
import kh.edu.istad.bo1m1restfulapi.model.User;
import kh.edu.istad.bo1m1restfulapi.repository.UserRepository;
import kh.edu.istad.bo1m1restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId());

        return UserResponse.builder()
                .id(savedUser.getId())
                .fullname(savedUser.getFullName())
                .isActive(savedUser.getIsActive())
                .build();
    }

    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found!"));

        log.info("Before mapping : {}", user);
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);
        log.info("After mapping : {}", user);

        User savedUser = userRepository.save(user);
        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found!"));
        userRepository.delete(user);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"));
    }
}
