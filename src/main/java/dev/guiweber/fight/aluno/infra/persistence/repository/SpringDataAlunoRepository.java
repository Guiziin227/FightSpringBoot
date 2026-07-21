package dev.guiweber.fight.aluno.infra.persistence.repository;

import dev.guiweber.fight.aluno.infra.persistence.entity.AlunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataAlunoRepository extends JpaRepository<AlunoEntity, Long> {
    Optional<AlunoEntity> findByEmail(String email);
}
