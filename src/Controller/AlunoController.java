package controller;

import model.Aluno;
import enums.StatusAluno;
import service.AlunoService;

public class AlunoController {

    private AlunoService service = new AlunoService();

    public Aluno cadastrar(String nome, String cpf, String telefone) {
        return service.cadastrar(nome, cpf, telefone);
    }

    public void alterarStatus(Long id, StatusAluno status) {
        service.alterarStatus(id, status);
    }

    public void listar() {
        for (Aluno a : service.listar()) {
            System.out.println(a.getId() + " - " + a.getNome() + " (" + a.getStatus() + ")");
        }
    }

    public Aluno buscarPorId(Long id) {
        return service.buscarPorId(id);
    }
}
