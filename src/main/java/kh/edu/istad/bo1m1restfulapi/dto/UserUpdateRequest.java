package kh.edu.istad.bo1m1restfulapi.dto;

import lombok.Builder;

@Builder
public record UserUpdateRequest(
        String name,
        Boolean isActive
){}
