package controller;

import model.Aluno;
import model.Matricula;
import model.Modalidade;
import service.MatriculaService;

import java.util.List;

public class MatriculaController {

    private final MatriculaService service = new MatriculaService();

    public Matricula matricular(Aluno aluno, List<Modalidade> modalidades) {
        return service.matricular(aluno, modalidades);
    }

    public void listar() {
        for (Matricula m : service.listar()) {
            System.out.print("ID: " + m.getId() + " - Aluno: " + m.getAluno().getNome() + " - Modalidades: ");
            for (Modalidade mod : m.getModalidades()) {
                System.out.print(mod.getTipo() + " ");
            }
            System.out.println();
        }
    }

    public Matricula buscarPorId(Long id) {
        return service.buscar(id);
    }
}
