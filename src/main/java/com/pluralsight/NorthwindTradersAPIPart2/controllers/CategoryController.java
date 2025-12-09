package com.pluralsight.NorthwindTradersAPIPart2.controllers;

import com.pluralsight.NorthwindTradersAPIPart2.models.Category;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoryController {
    private List<Category> categories;

    public CategoryController() {
        categories = new ArrayList<>();

        categories.add(new Category(1, "Drinks"));
        categories.add(new Category(2, "Chips"));
        categories.add(new Category(3, "Fruits"));
    }

    @RequestMapping(path = "/categories", method = RequestMethod.GET)
    public List<Category> getAllCategories(){
        return categories;
    }

    @RequestMapping(path = "/categories/{categoryID}", method = RequestMethod.GET)
    public Category getCategoryByID(@PathVariable int categoryID){
        for (Category category : categories) {
            if (category.getCategoryID() == categoryID){
                return category;
            }
        }
        return null;
    }

}
