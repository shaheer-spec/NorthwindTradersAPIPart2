package com.pluralsight.NorthwindTradersAPIPart2.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

    @RequestMapping(path = "/", method = RequestMethod.GET)
    public String index(){
        return "It's empty!";
    }
}
