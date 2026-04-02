package phoneselector.demo.server;

import phoneselector.demo.model.Criterion;

import java.util.List;

public interface CriterionService {

    List<Criterion> getAll();
    Criterion getById(Long id);
    void save(Criterion criterion);
    void delete(Long id);

}
