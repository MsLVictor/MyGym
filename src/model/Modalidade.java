package model;

import enums.TipoModalidade;

public class Modalidade {

    private Long id;
    private TipoModalidade tipo;

    public Modalidade() {}

    public Modalidade(Long id, TipoModalidade tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public Long getId() { return id; }
    public TipoModalidade getTipo() { return tipo; }

    public void setId(Long id) { this.id = id; }
    public void setTipo(TipoModalidade tipo) { this.tipo = tipo; }
}
