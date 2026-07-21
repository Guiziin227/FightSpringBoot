package dev.guiweber.fight.aluno.infra.persistence.adapter;

import dev.guiweber.fight.aluno.domain.model.Aluno;
import dev.guiweber.fight.aluno.domain.repository.AlunoRepository;
import dev.guiweber.fight.aluno.infra.persistence.entity.AlunoEntity;
import dev.guiweber.fight.aluno.infra.persistence.mapper.AlunoPersistenceMapper;
import dev.guiweber.fight.aluno.infra.persistence.repository.SpringDataAlunoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AlunoPersistenceAdapter implements AlunoRepository {

    private final SpringDataAlunoRepository repository;
    private final AlunoPersistenceMapper mapper;

    public AlunoPersistenceAdapter(SpringDataAlunoRepository repository, AlunoPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Aluno save(Aluno aluno) {
        AlunoEntity alunoEntity = repository.findByEmail(aluno.getEmail())
                .map(existingEntity -> {
                    mapper.updateEntityFromDomain(aluno, existingEntity);
                    return existingEntity;
                })
                .orElseGet(() -> mapper.toEntity(aluno));
        AlunoEntity savedEntity = repository.save(alunoEntity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Aluno> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Aluno> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Aluno> findByEmail(String email) {
        return repository.findByEmail(email).map(mapper::toDomain);
    }
}
