package kh.edu.istad.bo1m1restfulapi.dto;


public record UserCreateRequest(
        String username,
        String password,
        String fullName

) {

}
