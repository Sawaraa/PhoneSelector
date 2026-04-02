package phoneselector.demo.server;

import org.springframework.stereotype.Service;
import phoneselector.demo.model.Criterion;
import phoneselector.demo.repository.CriterionRepository;

import java.util.List;

@Service
public class CriterionServiceImpl implements CriterionService{

    private final CriterionRepository criterionRepository;

    public CriterionServiceImpl(CriterionRepository criterionRepository) {
        this.criterionRepository = criterionRepository;
    }

    @Override
    public List<Criterion> getAll() {
        return criterionRepository.findAll();
    }

    @Override
    public Criterion getById(Long id) {
        return criterionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Критерій з ID " + id + " не знайдено"));
    }

    @Override
    public void save(Criterion criterion) {
        List<Criterion> allCriteria = criterionRepository.findAll();

        // 2. Рахуємо суму ваг (виключаючи поточний критерій, якщо ми його редагуємо)
        double currentSum = allCriteria.stream()
                .filter(c -> !c.getId().equals(criterion.getId())) // пропустити себе при оновленні
                .mapToDouble(Criterion::getWeight)
                .sum();

        // 3. Перевіряємо, чи не перевищить нова сума одиницю
        if (currentSum + criterion.getWeight() > 1.0001) { // 1.0001 для уникнення проблем з точністю double
            throw new RuntimeException("Помилка: Сума ваг усіх критеріїв не може бути більшою за 1.0! Поточна сума без цього критерію: " + currentSum);
        }

        criterionRepository.save(criterion);
    }

    @Override
    public void delete(Long id) {
        if (!criterionRepository.existsById(id)) {
            throw new RuntimeException("Критерій не знайдено, видалення неможливе");
        }
        criterionRepository.deleteById(id);
    }
}
