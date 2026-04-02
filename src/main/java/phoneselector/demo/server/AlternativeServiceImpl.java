package phoneselector.demo.server;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import phoneselector.demo.model.Alternative;
import phoneselector.demo.repository.AlternativeRepository;

import java.util.List;

@Service
public class AlternativeServiceImpl implements AlternativeService {

    private final AlternativeRepository alternativeRepository;

    public AlternativeServiceImpl(AlternativeRepository alternativeRepository) {
        this.alternativeRepository = alternativeRepository;
    }

    @Override
    @Transactional
    public void save(Alternative alternative) {
        alternativeRepository.save(alternative);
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
        if (!alternativeRepository.existsById(id)) {
            throw new RuntimeException("Неможливо видалити: запис не існує");
        }
        alternativeRepository.deleteById(id);
    }

}
