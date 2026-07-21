package dev.guiweber.fight.modalidade.domain.repository;

import dev.guiweber.fight.modalidade.domain.model.Modalidade;

public interface ModalidadeRepository {

    Modalidade save(Modalidade modalidade);

    Modalidade update(Modalidade modalidade);

    void deleteById(Long id);

    Modalidade findById(Long id);

    boolean existsById(Long id);

}
