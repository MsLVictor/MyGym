package model;

import enums.StatusAluno;

public class Aluno extends Pessoa {

    private String telefone;
    private StatusAluno status = StatusAluno.ATIVO;

    public Aluno() {}

    public Aluno(Long id, String nome, String cpf, String telefone) {
        super(id, nome, cpf);
        this.telefone = telefone;
        this.status = StatusAluno.ATIVO;
    }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public StatusAluno getStatus() { return status; }
    public void setStatus(StatusAluno status) { this.status = status; }
}
