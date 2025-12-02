package service;

import model.Modalidade;
import enums.TipoModalidade;
import repository.ModalidadeRepository;
import java.util.List;

public class ModalidadeService {

    private ModalidadeRepository repo = new ModalidadeRepository();

    public Modalidade criar(TipoModalidade tipo) {
        Modalidade m = new Modalidade(null, tipo);
        return repo.salvar(m);
    }

    public List<Modalidade> listar() {
        return repo.listar();
    }

    public Modalidade buscar(Long id) {
        return repo.buscar(id);
    }
}
