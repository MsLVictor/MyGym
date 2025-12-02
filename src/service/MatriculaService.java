package service;

import model.Aluno;
import model.Matricula;
import model.Modalidade;
import repository.MatriculaRepository;
import java.util.List;

public class MatriculaService {

    private MatriculaRepository repo = new MatriculaRepository();

    public Matricula matricular(Aluno aluno, List<Modalidade> modalidades) {
        Matricula m = new Matricula(null, aluno, modalidades);
        return repo.salvar(m);
    }

    public List<Matricula> listar() {
        return repo.listar();
    }

    public Matricula buscar(Long id) {
        return repo.buscar(id);
    }
}
