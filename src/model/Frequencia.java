package model;

import java.time.LocalDateTime;

public class Frequencia {
    private Long id;
    private Long matriculaId;
    private LocalDateTime dataHora;

    public Frequencia(Long id, Long matriculaId) {
        this.id = id;
        this.matriculaId = matriculaId;
        this.dataHora = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getMatriculaId() { return matriculaId; }
    public void setMatriculaId(Long matriculaId) { this.matriculaId = matriculaId; }
    
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}
