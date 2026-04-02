package phoneselector.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import phoneselector.demo.model.Criterion;

@Repository
public interface CriterionRepository extends JpaRepository<Criterion, Long> {
}
