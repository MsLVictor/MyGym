package service;

import model.Matricula;
import model.Frequencia;
import repository.FrequenciaRepository;
import enums.StatusAluno;

public class AcessoService {

    private FrequenciaRepository repo = new FrequenciaRepository();

    public boolean realizarCheckIn(Matricula matricula) {
        if (matricula.getAluno().getStatus() == StatusAluno.ATIVO) {
            Frequencia f = new Frequencia(null, matricula.getId());
            repo.salvar(f);
            return true;
        }
        return false;
    }
}
