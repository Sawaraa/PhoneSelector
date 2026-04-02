package phoneselector.demo.server;

import phoneselector.demo.model.Alternative;

import java.util.List;

public interface AlternativeService {

    List<Alternative> getAll();

    Alternative getById(Long id);

    void save(Alternative alternative);

    void delete(Long id);


}
