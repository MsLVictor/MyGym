package service;

import model.Aluno;
import enums.StatusAluno;
import repository.AlunoRepository;
import java.util.List;

public class AlunoService {

    private AlunoRepository repo = new AlunoRepository();

    public Aluno cadastrar(String nome, String cpf, String telefone) {
        Aluno a = new Aluno(null, nome, cpf, telefone);
        return repo.salvar(a);
    }

    public List<Aluno> listar() {
        return repo.listar();
    }

    public void alterarStatus(Long id, StatusAluno status) {
        Aluno aluno = repo.buscar(id);
        if (aluno != null) {
            aluno.setStatus(status);
        }
    }

    public Aluno buscarPorId(Long id) {
        return repo.buscar(id);
    }
}
