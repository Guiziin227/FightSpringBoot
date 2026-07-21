package dev.guiweber.fight.aluno.infra.persistence.mapper;

import dev.guiweber.fight.aluno.domain.model.Aluno;
import dev.guiweber.fight.aluno.infra.persistence.entity.AlunoEntity;
import org.springframework.stereotype.Component;

@Component
public class AlunoPersistenceMapper {

    public AlunoEntity toEntity(Aluno aluno){
        return new AlunoEntity(
                null,
                aluno.getNome(),
                aluno.getDataNascimento(),
                aluno.getSexo(),
                aluno.getTelefone(),
                aluno.getEmail(),
                aluno.getObservacao(),
                aluno.getEndereco(),
                aluno.getNumeroEndereco(),
                aluno.getComplemento(),
                aluno.getBairro(),
                aluno.getCidade(),
                aluno.getEstado(),
                aluno.getCep()
        );
    }

    public Aluno toDomain (AlunoEntity alunoEntity) {
        return Aluno.restore(
                alunoEntity.getId(),
                alunoEntity.getNome(),
                alunoEntity.getDataNascimento(),
                alunoEntity.getSexo(),
                alunoEntity.getTelefone(),
                alunoEntity.getEmail(),
                alunoEntity.getObservacao(),
                alunoEntity.getEndereco(),
                alunoEntity.getNumeroEndereco(),
                alunoEntity.getComplemento(),
                alunoEntity.getBairro(),
                alunoEntity.getCidade(),
                alunoEntity.getEstado(),
                alunoEntity.getCep()
        );
    }

    public void updateEntityFromDomain(Aluno aluno, AlunoEntity alunoEntity) {
        alunoEntity.setNome(aluno.getNome());
        alunoEntity.setDataNascimento(aluno.getDataNascimento());
        alunoEntity.setSexo(aluno.getSexo());
        alunoEntity.setTelefone(aluno.getTelefone());
        alunoEntity.setEmail(aluno.getEmail());
        alunoEntity.setObservacao(aluno.getObservacao());
        alunoEntity.setEndereco(aluno.getEndereco());
        alunoEntity.setNumeroEndereco(aluno.getNumeroEndereco());
        alunoEntity.setComplemento(aluno.getComplemento());
        alunoEntity.setBairro(aluno.getBairro());
        alunoEntity.setCidade(aluno.getCidade());
        alunoEntity.setEstado(aluno.getEstado());
        alunoEntity.setCep(aluno.getCep());
    }
}
