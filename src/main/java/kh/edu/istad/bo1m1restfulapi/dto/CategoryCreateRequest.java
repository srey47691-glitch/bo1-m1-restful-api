package kh.edu.istad.bo1m1restfulapi.dto;

public record CategoryCreateRequest(
        String name,
        String product,
        String icon
) {
}
