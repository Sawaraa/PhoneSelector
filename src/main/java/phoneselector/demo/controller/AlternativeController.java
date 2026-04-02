package phoneselector.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import phoneselector.demo.model.Alternative;
import phoneselector.demo.server.AlternativeService;

@Controller
@RequestMapping("/alternative")
public class AlternativeController {

    private final AlternativeService alternativeService;

    public AlternativeController(AlternativeService alternativeService) {
        this.alternativeService = alternativeService;
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("alternative", new Alternative());
        return "alternative_create";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("alternative")Alternative alternative){
        alternativeService.save(alternative);
        return "redirect:/alternative";
    }

    @GetMapping
    public String listAlternatives(Model model) {
        model.addAttribute("alternatives", alternativeService.getAll());
        return "alternatives_list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        alternativeService.delete(id);
        return "redirect:/alternative";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Alternative alternative = alternativeService.getById(id);
        model.addAttribute("alternative", alternative);
        return "alternative_create";
    }

}
