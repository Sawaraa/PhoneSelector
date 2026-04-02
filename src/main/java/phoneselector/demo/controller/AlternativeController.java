package phoneselector.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import phoneselector.demo.dto.AlternativeForm;
import phoneselector.demo.model.Alternative;
import phoneselector.demo.model.Criterion;
import phoneselector.demo.model.Evaluation;
import phoneselector.demo.server.AlternativeService;
import phoneselector.demo.server.CriterionService;
import phoneselector.demo.server.EvaluationService;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/alternative")
public class AlternativeController {

    private final AlternativeService alternativeService;
    private final CriterionService criterionService;
    private final EvaluationService evaluationService;


    public AlternativeController(AlternativeService alternativeService, CriterionService criterionService, EvaluationService evaluationService) {
        this.alternativeService = alternativeService;
        this.criterionService = criterionService;
        this.evaluationService = evaluationService;
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        AlternativeForm form = new AlternativeForm();
        form.setAlternative(new Alternative());

        // Отримуємо всі критерії і створюємо для кожного "порожню" оцінку
        List<Criterion> criteria = criterionService.getAll();
        List<Evaluation> evaluations = criteria.stream().map(c -> {
            Evaluation e = new Evaluation();
            e.setCriterion(c);
            return e;
        }).collect(Collectors.toList());

        form.setEvaluations(evaluations);
        model.addAttribute("form", form);
        return "alternative_create";
    }

    @PostMapping("/save")
    @Transactional
    public String save(@ModelAttribute("form")AlternativeForm form){
        Alternative savedAlt = alternativeService.save(form.getAlternative());

        if (form.getAlternative().getId() != null) {
            evaluationService.deleteByAlternativeId(form.getAlternative().getId());
        }

        for (Evaluation eval : form.getEvaluations()) {
            eval.setAlternative(savedAlt);
            evaluationService.save(eval);
        }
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
        AlternativeForm form = new AlternativeForm();

        Alternative alternative = alternativeService.getById(id);
        form.setAlternative(alternative);

        List<Evaluation> evaluations = evaluationService.getByAlternativeId(id);

        List<Criterion> allCriteria = criterionService.getAll();

        for (Criterion c : allCriteria) {
            boolean exists = evaluations.stream()
                    .anyMatch(e -> e.getCriterion().getId().equals(c.getId()));
            if (!exists) {
                Evaluation newEval = new Evaluation();
                newEval.setCriterion(c);
                newEval.setAlternative(alternative);
                evaluations.add(newEval);
            }
        }

        form.setEvaluations(evaluations);
        model.addAttribute("form", form);

        return "alternative_create";
    }

}
