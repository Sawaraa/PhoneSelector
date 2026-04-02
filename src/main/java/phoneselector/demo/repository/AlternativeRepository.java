package phoneselector.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import phoneselector.demo.model.Alternative;

import java.util.List;

@Repository
public interface AlternativeRepository extends JpaRepository<Alternative, Long> {

    List<Alternative> findAllByOrderByIntegralScoreDesc();

}
