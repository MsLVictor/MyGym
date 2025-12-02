package repository;

import model.Matricula;

public class MatriculaRepository extends BaseRepository<Matricula> {

    @Override
    protected void setId(Matricula entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long getId(Matricula entity) {
        return entity.getId();
    }
}
