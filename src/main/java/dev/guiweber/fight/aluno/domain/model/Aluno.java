package dev.guiweber.fight.aluno.domain.model;

import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

@Getter
public class Aluno {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private Long id;

    private String nome;
    private LocalDate dataNascimento;
    private String sexo;
    private String telefone;
    private String email;
    private String observacao;

    private String endereco;
    private String numeroEndereco;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Aluno(
            Long id,
            String nome,
            LocalDate dataNascimento,
            String sexo,
            String telefone,
            String email,
            String observacao,
            String endereco,
            String numeroEndereco,
            String complemento,
            String bairro,
            String cidade,
            String estado,
            String cep,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;

        this.nome = validarNome(nome);
        this.dataNascimento = validarDataNascimento(dataNascimento);
        this.sexo = validarSexo(sexo);
        this.telefone = telefone;
        this.email = validarEmail(email);
        this.observacao = observacao;

        this.endereco = endereco;
        this.numeroEndereco = numeroEndereco;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = normalizarEstado(estado);
        this.cep = cep;

        this.createdAt = Objects.requireNonNull(
                createdAt,
                "Data de criação não pode ser nula"
        );

        this.updatedAt = Objects.requireNonNull(
                updatedAt,
                "Data de atualização não pode ser nula"
        );
    }

    public static Aluno create(
            String nome,
            LocalDate dataNascimento,
            String sexo,
            String telefone,
            String email,
            String observacao,
            String endereco,
            String numeroEndereco,
            String complemento,
            String bairro,
            String cidade,
            String estado,
            String cep
    ) {
        LocalDateTime agora = LocalDateTime.now();

        return new Aluno(
                null,
                nome,
                dataNascimento,
                sexo,
                telefone,
                email,
                observacao,
                endereco,
                numeroEndereco,
                complemento,
                bairro,
                cidade,
                estado,
                cep,
                agora,
                agora
        );
    }

    public static Aluno restore(
            Long id,
            String nome,
            LocalDate dataNascimento,
            String sexo,
            String telefone,
            String email,
            String observacao,
            String endereco,
            String numeroEndereco,
            String complemento,
            String bairro,
            String cidade,
            String estado,
            String cep,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        Objects.requireNonNull(id, "ID não pode ser nulo ao restaurar um aluno");

        return new Aluno(
                id,
                nome,
                dataNascimento,
                sexo,
                telefone,
                email,
                observacao,
                endereco,
                numeroEndereco,
                complemento,
                bairro,
                cidade,
                estado,
                cep,
                createdAt,
                updatedAt
        );
    }

    public void atualizarDadosPessoais(
            String nome,
            LocalDate dataNascimento,
            String sexo,
            String telefone,
            String email,
            String observacao
    ) {
        this.nome = validarNome(nome);
        this.dataNascimento = validarDataNascimento(dataNascimento);
        this.sexo = validarSexo(sexo);
        this.telefone = telefone;
        this.email = validarEmail(email);
        this.observacao = observacao;
        atualizarDataDeModificacao();
    }

    public void atualizarEndereco(
            String endereco,
            String numeroEndereco,
            String complemento,
            String bairro,
            String cidade,
            String estado,
            String cep
    ) {
        this.endereco = endereco;
        this.numeroEndereco = numeroEndereco;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = normalizarEstado(estado);
        this.cep = cep;
        atualizarDataDeModificacao();
    }

    private static String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Nome não pode ser nulo ou vazio"
            );
        }

        return nome.trim();
    }

    private static String validarEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "E-mail não pode ser nulo ou vazio"
            );
        }

        String emailNormalizado = email.trim().toLowerCase(Locale.ROOT);

        if (!EMAIL_PATTERN.matcher(emailNormalizado).matches()) {
            throw new IllegalArgumentException("E-mail inválido");
        }

        return emailNormalizado;
    }

    private static LocalDate validarDataNascimento(
            LocalDate dataNascimento
    ) {
        if (dataNascimento == null) {
            throw new IllegalArgumentException(
                    "Data de nascimento não pode ser nula"
            );
        }

        if (dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Data de nascimento não pode estar no futuro"
            );
        }

        return dataNascimento;
    }

    private static String validarSexo(String sexo) {
        if (sexo == null || sexo.isBlank()) {
            throw new IllegalArgumentException(
                    "Sexo não pode ser nulo ou vazio"
            );
        }

        String sexoNormalizado = sexo.trim().toUpperCase(Locale.ROOT);

        if (!sexoNormalizado.equals("M")
                && !sexoNormalizado.equals("F")) {
            throw new IllegalArgumentException(
                    "Sexo deve ser M ou F"
            );
        }

        return sexoNormalizado;
    }

    private static String normalizarEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            return null;
        }

        String estadoNormalizado =
                estado.trim().toUpperCase(Locale.ROOT);

        if (estadoNormalizado.length() != 2) {
            throw new IllegalArgumentException(
                    "Estado deve possuir dois caracteres"
            );
        }

        return estadoNormalizado;
    }

    private void atualizarDataDeModificacao() {
        this.updatedAt = LocalDateTime.now();
    }
}