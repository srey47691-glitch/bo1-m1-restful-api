package kh.edu.istad.bo1m1restfulapi.controller;

import kh.edu.istad.bo1m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.bo1m1restfulapi.dto.UserResponse;
import kh.edu.istad.bo1m1restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.bo1m1restfulapi.mapper.UserMapper;
import kh.edu.istad.bo1m1restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;

    @PatchMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest
            ){
        return userService.updateById(id,userUpdateRequest);
    }





    @ResponseStatus(HttpStatus.NO_CONTENT) //
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {
        userService.deletById(id);
    }

    // customize response status code
    @PatchMapping("{/id}")
    public UserResponse updateById(@PathVariable UUID id,
                                   @RequestBody UserCreateRequest userCreateRequest){
        return  userService.updateById(id,userCreateRequest);
    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserResponse create(@RequestBody UserCreateRequest userCreateRequest) {
        return userService.create(userCreateRequest);
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();


    }
    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id){
        return  userService.getById(id);

    }


}


