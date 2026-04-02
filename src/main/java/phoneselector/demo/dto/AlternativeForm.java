package phoneselector.demo.dto;

import lombok.Getter;
import lombok.Setter;
import phoneselector.demo.model.Alternative;
import phoneselector.demo.model.Evaluation;

import java.util.List;

@Getter
@Setter
public class AlternativeForm {
    private Alternative alternative;
    private List<Evaluation> evaluations;
}
