package dev.guiweber.fight.graduacao.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
public class Graduacao {

    private final Long id;
    private final Long modalidadeId;
    private String nome;

    private Graduacao(Long id, String nome, Long modalidadeId) {
        this.id = id;
        this.nome = validateNome(nome);
        this.modalidadeId = modalidadeId;
    }

    public static Graduacao create(String nome, Long modalidadeId) {
        return new Graduacao(null, nome, modalidadeId);
    }

    public static Graduacao restore(Long id, String nome, Long modalidadeId) {
        Objects.requireNonNull(id, "ID não pode ser nulo ao restaurar uma graduação");
        Objects.requireNonNull(nome, "Nome não pode ser nulo ao restaurar uma graduação");
        Objects.requireNonNull(modalidadeId, "Modalidade não pode ser nula ao restaurar uma graduação");
        return new Graduacao(id, nome, modalidadeId);
    }

    private String validateNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome da graduação não pode ser nulo ou vazio.");
        }
        return nome.trim();
    }

    public void atualizarNome(String nome) {
        this.nome = validateNome(nome);
    }
}