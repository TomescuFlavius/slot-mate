package ro.mycode.app.category.service;

import ro.mycode.app.category.dtos.CategoryResponse;
import ro.mycode.app.category.dtos.CategoryResponseList;
import ro.mycode.app.category.exceptions.CategoryNotFoundException;

import java.util.List;

public interface CategoryQueryService {

    List<CategoryResponse> getAllCategories();
}
