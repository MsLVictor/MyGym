package repository;

import java.util.*;

public abstract class BaseRepository<T> {

    private final Map<Long, T> banco = new HashMap<>();
    private Long sequence = 1L;

    /**
     * Cada entidade precisa ter setId() implementado.
     */
    protected abstract void setId(T entity, Long id);

    /**
     * Cada entidade precisa ter getId() implementado.
     */
    protected abstract Long getId(T entity);

    /**
     * Salva uma nova entidade e gera ID automaticamente.
     */
    public T salvar(T entity) {
        Long id = sequence++;
        setId(entity, id);
        banco.put(id, entity);
        return entity;
    }

    /**
     * Busca uma entidade pelo ID.
     */
    public T buscar(Long id) {
        return banco.get(id);
    }

    /**
     * Retorna todos os registros.
     */
    public List<T> listar() {
        return new ArrayList<>(banco.values());
    }

    /**
     * Remove um registro pelo ID.
     */
    public void excluir(Long id) {
        banco.remove(id);
    }
}
