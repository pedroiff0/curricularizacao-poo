package cavil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String URL = "jdbc:sqlite:cavil.db";

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
