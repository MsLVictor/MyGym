package model;

import java.util.List;

public class Matricula {

    private Long id;
    private Aluno aluno;
    private List<Modalidade> modalidades;

    public Matricula() {}

    public Matricula(Long id, Aluno aluno, List<Modalidade> modalidades) {
        this.id = id;
        this.aluno = aluno;
        this.modalidades = modalidades;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public List<Modalidade> getModalidades() {
        return modalidades;
    }

    public void setModalidades(List<Modalidade> modalidades) {
        this.modalidades = modalidades;
    }
}
