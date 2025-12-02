package controller;

import model.Professor;
import service.ProfessorService;

import java.util.List;

public class ProfessorController {

    private final ProfessorService service = new ProfessorService();

    public Professor cadastrar(Professor p) {
        return service.cadastrar(p);
    }

    public List<Professor> listar() {
        return service.listar();
    }

    public Professor buscar(Long id) {
        return service.buscar(id);
    }

    public Professor atualizar(Long id, Professor p) {
        return service.atualizar(id, p);
    }

    public void excluir(Long id) {
        service.excluir(id);
    }
}
