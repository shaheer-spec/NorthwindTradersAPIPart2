package com.pluralsight.NorthwindTradersAPIPart2.controllers;

import com.pluralsight.NorthwindTradersAPIPart2.models.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {
    private List<Product> products;

    public ProductController() {
        products = new ArrayList<>();

        products.add(new Product(1, "Mountain Dew", 1, 1.50));
        products.add(new Product(2, "Cheddar", 4, 5.50));
        products.add(new Product(3, "Steak", 6, 20.50));

    }

    @RequestMapping(path = "/products", method = RequestMethod.GET)
    public List<Product> getAllProducts(){
        return products;
    }

    @RequestMapping(path = "/products/{productId}", method = RequestMethod.GET)
    public Product getProductByID(@PathVariable int productId){
        for (Product product : products) {
            if (product.getProductId() == productId){
                return product;
            }
        }
        return null;
    }
}
