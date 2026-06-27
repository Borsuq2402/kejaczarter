package pl.kejaczarter.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.kejaczarter.repository.YachtRepository;

@Controller
public class YachtController {

    private final YachtRepository yachtRepository;

    public YachtController(YachtRepository yachtRepository) {
        this.yachtRepository = yachtRepository;
    }

    @GetMapping("/yachts")
    public String yachts(Model model) {
        model.addAttribute("yachts", yachtRepository.findAll());
        return "yachts";
    }
}
