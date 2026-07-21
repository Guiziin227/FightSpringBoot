package dev.guiweber.fight.modalidade.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
public class Modalidade {

    private Long id;
    private String name;
    private Boolean ativo;

    public Modalidade(
            Long id,
            String name,
            Boolean ativo) {
        validateName(name);

        this.id = id;
        this.name = validateName(name);
        this.ativo = ativo;
    }

    public static Modalidade create(
            String name,
            Boolean ativo
    ){
        return new Modalidade(
                null,
                name,
                ativo);
    }

    public static Modalidade restore(
            Long id,
            String name,
            Boolean ativo
    ){
        Objects.requireNonNull(id, "ID de Modalidade não pode ser nulo");
        Objects.requireNonNull(name, "Nome de Modalidade não pode ser nulo");
        Objects.requireNonNull(ativo, "Ativo de Modalidade não pode ser nulo");

        return new Modalidade(
                id,
                name,
                ativo);
    }



    private void updateModalidade(
            String name,
            Boolean ativo
    ){
        this.name = validateName(name);
        this.ativo = ativo;
    }


    public void active(){
        this.ativo = true;
    }

    public void deactive(){
        this.ativo = false;
    }

    private String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome da modalidade não pode ser nulo ou vazio.");
        }
        return name;
    }
}
