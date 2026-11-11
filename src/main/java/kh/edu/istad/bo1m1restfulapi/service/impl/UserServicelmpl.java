package kh.edu.istad.bo1m1restfulapi.service.impl;


import kh.edu.istad.bo1m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.bo1m1restfulapi.dto.UserResponse;
import kh.edu.istad.bo1m1restfulapi.service.UserService;
import kh.edu.istad.bo1m1restfulapi.model.User;
import kh.edu.istad.bo1m1restfulapi.repository.UserRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServicelmpl  implements UserService {
    private final UserRepository userRepository;

    @Override
    public void deletById(UUID id) {
        // valldata user ID
        if(!userRepository.checkById((UUID) id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found!"
            );
        }
        userRepository.deleteOne(id);

    }

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest){
        //1 Map data from dto to domain model
        User user = new User();
        user.setUsername(userCreateRequest.username());
        user.setPassword(userCreateRequest.password());
        user.setFullname(userCreateRequest.fullName());
        //2.Manage system data
        user.setId(UUID.randomUUID());
        user.setIsActive(true);
        //TODO: write your business logic here
        //3. Save data
        userRepository.insertOne(user);

        //4. Map data from domain nodel to dto
        return  new UserResponse(
                user.getId(),
                user.getFullname(),
                user.getIsActive()
        );


    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.selectAll()
                .stream()
                .map(user -> new UserResponse(user.getId(),
                        user.getFullname(),
                        user.getIsActive()))
                .toList();
    }

    @Override
    public User getById(UUID id) {
        return null;
    }
}

