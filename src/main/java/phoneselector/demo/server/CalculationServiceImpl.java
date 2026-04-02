package phoneselector.demo.server;

import org.springframework.stereotype.Service;
import phoneselector.demo.model.Alternative;
import phoneselector.demo.model.Criterion;
import phoneselector.demo.model.Evaluation;
import phoneselector.demo.model.Type;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CalculationServiceImpl implements CalculationService{

    private final AlternativeService alternativeService;
    private final CriterionService criterionService;
    private final EvaluationService evaluationService;

    public CalculationServiceImpl(AlternativeService alternativeService, CriterionService criterionService, EvaluationService evaluationService) {
        this.alternativeService = alternativeService;
        this.criterionService = criterionService;
        this.evaluationService = evaluationService;
    }

    @Override
    public Map<Long, Double> calculateRatings() {
        List<Alternative> alternatives = alternativeService.getAll();
        List<Criterion> criteria = criterionService.getAll();

        // Сирі дані: Map<AltID, Map<CritID, Double>>
        Map<Long, Map<Long, Double>> rawMatrix = getRawMatrix(alternatives, criteria);

        //  Min/Max для кожного критерію
        Map<Long, Double> maxValues = findExtremums(criteria, rawMatrix, true);
        Map<Long, Double> minValues = findExtremums(criteria, rawMatrix, false);

        Map<Long, Double> ratings = new HashMap<>();

        // Розрахунок фінального бала
        for (Alternative alt : alternatives) {
            double totalScore = 0;
            for (Criterion crit : criteria) {
                double rawValue = rawMatrix.get(alt.getId()).getOrDefault(crit.getId(), 0.0);

                // Викликаємо метод нормалізації
                double normValue = normalize(rawValue,
                        minValues.get(crit.getId()),
                        maxValues.get(crit.getId()),
                        crit.getType().name());

                totalScore += normValue * crit.getWeight();
            }
            ratings.put(alt.getId(), Math.round(totalScore * 1000.0) / 1000.0);
        }
        return ratings;
    }

    private Map<Long, Map<Long, Double>> getRawMatrix(List<Alternative> alternatives, List<Criterion> criteria) {
        List<Evaluation> evaluations = evaluationService.getAll();
        Map<Long, Map<Long, Double>> matrix = new HashMap<>();

        for (Alternative alt : alternatives) {
            Map<Long, Double> altValues = new HashMap<>();
            for (Criterion crit : criteria) {
                double val = evaluations.stream()
                        .filter(e -> e.getAlternative().getId().equals(alt.getId()) && e.getCriterion().getId().equals(crit.getId()))
                        .mapToDouble(Evaluation::getValue).findFirst().orElse(0.0);
                altValues.put(crit.getId(), val);
            }
            matrix.put(alt.getId(), altValues);
        }
        return matrix;
    }

    private Map<Long, Double> findExtremums(List<Criterion> criteria, Map<Long, Map<Long, Double>> matrix, boolean isMax) {
        Map<Long, Double> result = new HashMap<>();
        for (Criterion crit : criteria) {
            List<Double> values = matrix.values().stream()
                    .map(m -> m.getOrDefault(crit.getId(), 0.0)).toList();

            if (values.isEmpty()) {
                result.put(crit.getId(), 0.0);
                continue;
            }

            double val = isMax ? Collections.max(values) : Collections.min(values);
            result.put(crit.getId(), val);
        }
        return result;
    }

    private double normalize(double value, double min, double max, String type) {
        if (max - min == 0) return 1.0;

        if (type.equals(Type.MAX.name())) {
            return (value - min) / (max - min);
        } else {
            return (max - value) / (max - min);
        }
    }
}
