package phoneselector.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import phoneselector.demo.model.Criterion;
import phoneselector.demo.server.CriterionService;

@Controller
@RequestMapping("/criterion")
public class CriterionController {

    private final CriterionService criterionService;

    public CriterionController(CriterionService criterionService) {
        this.criterionService = criterionService;
    }

    @GetMapping
    public String listCriteria(Model model) {
        model.addAttribute("criteria", criterionService.getAll());
        return "criteria_list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("criterion", new Criterion());
        return "criterion_create";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("criterion") Criterion criterion, Model model) {
        try {
            criterionService.save(criterion);
            return "redirect:/criterion";
        } catch (RuntimeException e) {
            // Якщо виникла помилка (сума > 1), повертаємо користувача на форму з текстом помилки
            model.addAttribute("errorMessage", e.getMessage());
            return "criterion_create";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("criterion", criterionService.getById(id));
        return "criterion_create";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        criterionService.delete(id);
        return "redirect:/criterion";
    }
}
