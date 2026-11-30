package kh.edu.istad.bo1m1restfulapi.service;

import kh.edu.istad.bo1m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.bo1m1restfulapi.dto.UserResponse;
import kh.edu.istad.bo1m1restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.bo1m1restfulapi.model.User;

import java.util.List;
import java.util.UUID;
public interface UserService {
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);
    // Delete user by ID
    //Return type
    //Parameter

    void deleteById(UUID id);

    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);
}
