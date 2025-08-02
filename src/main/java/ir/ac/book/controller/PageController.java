package ir.ac.book.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class PageController {
    @GetMapping
    public String home() {
        return "home";
    }

    @GetMapping("/add")
    public String addProduct() {
        return "addProduct";
    }
}
