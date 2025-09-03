package org.example.prudwi_ceo_ecommerce_website.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String greet()
    {
        return "PRUDWICEO WELCOME";
    }
}
