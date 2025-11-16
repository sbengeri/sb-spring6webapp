package ai.supaths.spring6webapp.controllers;

import ai.supaths.spring6webapp.services.AuthorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AuthorController {
    private final AuthorService authorService;
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @RequestMapping("/authors")
    public String getAuthors(Model model) {
        System.out.println("getBooks");
        model.addAttribute("authors", authorService.findAll());
        return "authors";
    }
}
