package repository;

import model.Aluno;

public class AlunoRepository extends BaseRepository<Aluno> {

    @Override
    protected void setId(Aluno entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Long getId(Aluno entity) {
        return entity.getId();
    }
}
