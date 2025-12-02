package service;

import model.Professor;
import repository.ProfessorRepository;
import java.util.List;

public class ProfessorService {

    private ProfessorRepository repo = new ProfessorRepository();

    public Professor cadastrar(Professor p) {
        return repo.salvar(p);
    }

    public List<Professor> listar() {
        return repo.listar();
    }

    public Professor buscar(Long id) {
        return repo.buscar(id);
    }

    public Professor atualizar(Long id, Professor p) {
        Professor existente = repo.buscar(id);
        if (existente != null) {
            existente.setNome(p.getNome());
            existente.setCpf(p.getCpf());
        }
        return existente;
    }

    public void excluir(Long id) {
        repo.excluir(id);
    }
}
