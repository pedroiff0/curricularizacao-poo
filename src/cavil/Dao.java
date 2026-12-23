package cavil;

import java.sql.SQLException;
import java.util.List;

public interface Dao<T> {

    void inserir(T obj) throws SQLException;

    void atualizar(T obj) throws SQLException;

    void remover(long id) throws SQLException;

    T buscarPorId(long id) throws SQLException;

    List<T> listar() throws SQLException;
}
