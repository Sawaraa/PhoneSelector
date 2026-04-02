package phoneselector.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import phoneselector.demo.model.Alternative;
import phoneselector.demo.model.Criterion;
import phoneselector.demo.model.Evaluation;
import phoneselector.demo.server.AlternativeService;
import phoneselector.demo.server.CalculationService;
import phoneselector.demo.server.CriterionService;
import phoneselector.demo.server.EvaluationService;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class ResultController {

    private final CalculationService calculationService;
    private final AlternativeService alternativeService;
    private final CriterionService criterionService;
    private final EvaluationService evaluationService;

    public ResultController(CalculationService calculationService, AlternativeService alternativeService, CriterionService criterionService, EvaluationService evaluationService) {
        this.calculationService = calculationService;
        this.alternativeService = alternativeService;
        this.criterionService = criterionService;
        this.evaluationService = evaluationService;
    }

    @GetMapping("/")
    public String showResults(Model model) {
        // Вихідні дані
        List<Alternative> alternatives = alternativeService.getAll();
        List<Criterion> criteria = criterionService.getAll();
        List<Evaluation> allEvaluations = evaluationService.getAll();

        // алгоритм SAW
        Map<Long, Double> ratings = calculationService.calculateRatings();

        List<Alternative> sortedAlternatives = alternatives.stream()
                .sorted((a1, a2) -> {
                    Double r1 = ratings.getOrDefault(a1.getId(), 0.0);
                    Double r2 = ratings.getOrDefault(a2.getId(), 0.0);
                    return r2.compareTo(r1);
                })
                .collect(Collectors.toList());

        Criterion topCriterion = criteria.stream()
                .max(Comparator.comparingDouble(Criterion::getWeight))
                .orElse(null);

        model.addAttribute("alternatives", sortedAlternatives);
        model.addAttribute("criteria", criteria);
        model.addAttribute("ratings", ratings);
        model.addAttribute("allEvaluations", allEvaluations);
        model.addAttribute("topCriterion", topCriterion);

        return "decision_results";
    }

    @GetMapping("/matrix")
    public String showMatrix(Model model) {
        model.addAttribute("alternatives", alternativeService.getAll());
        model.addAttribute("criteria", criterionService.getAll());
        model.addAttribute("allEvaluations", evaluationService.getAll());
        return "evaluation_matrix";
    }

}
