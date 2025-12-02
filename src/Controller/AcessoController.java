package controller;

import model.Matricula;
import service.AcessoService;

public class AcessoController {

    private AcessoService service = new AcessoService();

    public void realizarCheckIn(Matricula matricula) {
        boolean liberado = service.realizarCheckIn(matricula);

        if (liberado)
            System.out.println("Acesso LIBERADO!");
        else
            System.out.println("Acesso NEGADO! Aluno inadimplente.");
    }
}
