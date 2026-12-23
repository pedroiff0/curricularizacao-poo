package cavil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) throws SQLException {
        System.out.println("=== Teste de Conexão JDBC ===");

        try (Connection conn = ConexaoBanco.abrir()) {
            System.out.println("Conexão aberta com sucesso: " + !conn.isClosed());

            System.out.println("\n=== Teste simples do Dao<Linha> ===");
            Dao<Linha> linhaDao = new Dao<Linha>() {
                private final List<Linha> banco = new ArrayList<>();

                @Override
                public void inserir(Linha obj) throws SQLException {
                    banco.add(obj);
                }

                @Override
                public void atualizar(Linha obj) throws SQLException {
                }

                @Override
                public void remover(long id) throws SQLException {
                    if (id >= 0 && id < banco.size()) {
                        banco.remove((int) id);
                    }
                }

                @Override
                public Linha buscarPorId(long id) throws SQLException {
                    if (id >= 0 && id < banco.size()) {
                        return banco.get((int) id);
                    }
                    return null;
                }

                @Override
                public List<Linha> listar() throws SQLException {
                    return new ArrayList<>(banco);
                }
            };

            Linha linha = new Linha();
            linhaDao.inserir(linha);
            System.out.println("Linhas cadastradas: " + linhaDao.listar().size());
            System.out.println("Busca id 0 encontrada: " + (linhaDao.buscarPorId(0) != null));
            linhaDao.remover(0);
            System.out.println("Linhas após remover: " + linhaDao.listar().size());
        }
    }
}
