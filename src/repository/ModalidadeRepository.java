package repository;

import model.Modalidade;

public class ModalidadeRepository extends BaseRepository<Modalidade> {

    @Override
    protected void setId(Modalidade entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long getId(Modalidade entity) {
        return entity.getId();
    }
}
