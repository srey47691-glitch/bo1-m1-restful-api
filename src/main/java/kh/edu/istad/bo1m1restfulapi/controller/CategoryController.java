package kh.edu.istad.bo1m1restfulapi.controller;

import kh.edu.istad.bo1m1restfulapi.dto.CategoryResponse;
import kh.edu.istad.bo1m1restfulapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import kh.edu.istad.bo1m1restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.bo1m1restfulapi.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final UserRepository repository;
    private final CategoryService categoryService;


    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        categoryService.deleteById(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoryResponse create(@RequestBody CategoryCreateRequest categoryCreateRequest)

    {
        return categoryService.create(categoryCreateRequest);

    }

    @GetMapping
    public List<CategoryResponse> getAll() {
        return categoryService.getId();
    }

    @GetMapping("/{id}")
    public CategoryResponse getById(@PathVariable Integer id)
    {
        return categoryService.getById(id);
    }

}


