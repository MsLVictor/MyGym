package repository;

import model.Frequencia;

public class FrequenciaRepository extends BaseRepository<Frequencia> {

    @Override
    protected void setId(Frequencia entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long getId(Frequencia entity) {
        return entity.getId();
    }
}
