package controller;

import model.Modalidade;
import enums.TipoModalidade;
import service.ModalidadeService;

public class ModalidadeController {

    private ModalidadeService service = new ModalidadeService();

    public Modalidade criar(TipoModalidade tipo) {
        return service.criar(tipo);
    }

    public void listar() {
        for (Modalidade m : service.listar()) {
            System.out.println(m.getId() + " - " + m.getTipo());
        }
    }

    public Modalidade buscarPorId(Long id) {
        return service.buscar(id);
    }
}
