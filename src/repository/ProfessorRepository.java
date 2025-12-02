package repository;

import model.Professor;

public class ProfessorRepository extends BaseRepository<Professor> {

    @Override
    protected void setId(Professor entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long getId(Professor entity) {
        return entity.getId();
    }
}
