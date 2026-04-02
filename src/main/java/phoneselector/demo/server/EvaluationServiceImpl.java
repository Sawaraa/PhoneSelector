package phoneselector.demo.server;

import org.springframework.stereotype.Service;
import phoneselector.demo.model.Evaluation;
import phoneselector.demo.repository.EvaluationRepository;

import java.util.List;

@Service
public class EvaluationServiceImpl implements EvaluationService {

    private final EvaluationRepository evaluationRepository;

    public EvaluationServiceImpl(EvaluationRepository evaluationRepository) {
        this.evaluationRepository = evaluationRepository;
    }

    @Override
    public void save(Evaluation evaluation) {
        evaluationRepository.save(evaluation);
    }

    @Override
    public List<Evaluation> getByAlternativeId(Long alternativeId) {
        return evaluationRepository.findByAlternativeId(alternativeId);
    }

    @Override
    public List<Evaluation> getAll() {
        return evaluationRepository.findAll();
    }

    @Override
    public void deleteByAlternativeId(Long alternativeId) {
        evaluationRepository.deleteByAlternativeId(alternativeId);
    }
}
