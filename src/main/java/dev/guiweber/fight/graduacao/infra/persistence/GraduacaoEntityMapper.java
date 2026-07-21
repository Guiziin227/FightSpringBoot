package dev.guiweber.fight.graduacao.infra.persistence;

import dev.guiweber.fight.graduacao.domain.model.Graduacao;
import dev.guiweber.fight.modalidade.domain.model.Modalidade;
import dev.guiweber.fight.modalidade.domain.repository.ModalidadeRepository;

public class GraduacaoEntityMapper {

    private final ModalidadeRepository modalidadeRepository;

    public GraduacaoEntityMapper(ModalidadeRepository modalidadeRepository) {
        this.modalidadeRepository = modalidadeRepository;
    }

    public Graduacao toDomain(GraduacaoEntity entity) {
        Modalidade modalidade = null;
        if (entity.getModalidadeId() != null) {
            modalidade = modalidadeRepository.findById(entity.getModalidadeId());
        }
        return Graduacao.restore(entity.getId(), entity.getNome(), modalidade);
    }

    public GraduacaoEntity toEntity(Graduacao graduacao) {
        GraduacaoEntity entity = new GraduacaoEntity();
        entity.setId(graduacao.getId());
        entity.setNome(graduacao.getNome());
        entity.setModalidadeId(graduacao.getModalidadeId() != null ? graduacao.getModalidadeId().getId() : null);
        return entity;
    }
}