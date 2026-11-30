package kh.edu.istad.bo1m1restfulapi.mapper;


import kh.edu.istad.bo1m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.bo1m1restfulapi.dto.UserResponse;
import kh.edu.istad.bo1m1restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.bo1m1restfulapi.model.User;
import org.mapstruct.*;
import org.springframework.stereotype.Component;
@Mapper(componentModel="spring")
public interface UserMapper {
    //
    //
    //
    UserResponse mapUserToUserResponse(User user);
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    User mapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserUpdateRequestToUser(
            UserUpdateRequest userUpdateRequest,
            @MappingTarget User user
    );
}
