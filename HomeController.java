package com.assisgnment10.assisgnment10.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    
    @RequestMapping( value ={"","/", "/home"})
    public String home( Model model) {
        model.addAttribute("username", "Dhananjay Pawar");
        model.addAttribute("userId", 101);
        model.addAttribute("role", "USER");
        return "home"; 
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        model.addAttribute("isLoggedIn", true);
        return "profile"; 
    }
}
