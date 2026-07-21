package dev.guiweber.fight.aluno.domain.repository;

import dev.guiweber.fight.aluno.domain.model.Aluno;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository {

    Aluno save(Aluno aluno);

    Optional<Aluno> findById(Long id);

    List<Aluno> findAll();

    Optional<Aluno> findByEmail(String email);
}
