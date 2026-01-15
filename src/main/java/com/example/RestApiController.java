package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RestApiController {
    @GetMapping("/sayHiShahidYouDidIt")
    public String sayHiShahidYouDidIt() {
        return Main.sayHiShahidYouDidIt();
    }
}