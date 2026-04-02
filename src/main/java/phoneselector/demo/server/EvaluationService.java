package phoneselector.demo.server;

import phoneselector.demo.model.Evaluation;

import java.util.List;

public interface EvaluationService {

    void save(Evaluation evaluation);

    List<Evaluation> getByAlternativeId(Long alternativeId);

    List<Evaluation> getAll();

    void deleteByAlternativeId(Long alternativeId);

}
