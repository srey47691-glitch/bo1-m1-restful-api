package kh.edu.istad.bo1m1restfulapi.dto;


import lombok.Builder;

import java.util.UUID;
@Builder
public record UserResponse(
        UUID id,
        String fullname,
        Boolean isActive

) {

}
