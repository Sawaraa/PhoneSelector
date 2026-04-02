package phoneselector.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import phoneselector.demo.model.Evaluation;

import java.util.List;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {

    List<Evaluation> findByAlternativeId(Long alternativeId);
    void deleteByAlternativeId(Long alternativeId);
    void deleteByCriterionId(Long criterionId);
}
