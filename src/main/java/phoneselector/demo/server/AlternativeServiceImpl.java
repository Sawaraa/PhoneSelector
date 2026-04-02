package phoneselector.demo.server;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import phoneselector.demo.model.Alternative;
import phoneselector.demo.repository.AlternativeRepository;

import java.util.List;

@Service
public class AlternativeServiceImpl implements AlternativeService {

    private final AlternativeRepository alternativeRepository;
    private final EvaluationService evaluationService;

    public AlternativeServiceImpl(AlternativeRepository alternativeRepository, EvaluationService evaluationService) {
        this.alternativeRepository = alternativeRepository;
        this.evaluationService = evaluationService;
    }

    @Override
    @Transactional
    public Alternative save(Alternative alternative) {
        return alternativeRepository.save(alternative);
    }

    @Override
    public List<Alternative> getAll() {
        return alternativeRepository.findAll();
    }


    @Override
    public Alternative getById(Long id) {
        return alternativeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Альтернативу не знайдено"));
    }


    @Override
    @Transactional
    public void delete(Long id) {
        evaluationService.deleteByAlternativeId(id);
        alternativeRepository.deleteById(id);
    }

}
