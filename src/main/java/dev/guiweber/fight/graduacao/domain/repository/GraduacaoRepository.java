package dev.guiweber.fight.graduacao.domain.repository;

import dev.guiweber.fight.graduacao.domain.model.Graduacao;

public interface GraduacaoRepository {

    Graduacao save(Graduacao graduacao);

    Graduacao update(Graduacao graduacao);

    void deleteById(Long id);

    Graduacao findById(Long id);

    boolean existsById(Long id);

}