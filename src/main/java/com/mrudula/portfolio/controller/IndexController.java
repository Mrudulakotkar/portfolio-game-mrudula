package com.mrudula.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller to serve the index.html at the root level.
 * Allows the frontend to be accessible at http://localhost:8080/
 */
@Controller
public class IndexController {

    /**
     * Serve index.html at root path
     * Maps GET / to the classpath:/templates/index.html
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }
}
