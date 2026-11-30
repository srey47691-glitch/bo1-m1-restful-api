package kh.edu.istad.bo1m1restfulapi.dto;

import lombok.Builder;

@Builder
public record CategoryResponse(
        Integer id,
        String name,
        String icon,
        String product
) {

}
