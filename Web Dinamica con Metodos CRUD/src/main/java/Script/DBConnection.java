package Script;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static final String URL = "jdbc:mysql:agrega la base de datos aqui  con el localhost se me olvida tienens que crear la base de datos tu mism@ guiate de los metodos que ahi estan todo";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión exitosa");
        } catch (Exception e) {
            System.out.println("Error en la conexión");
            e.printStackTrace();
        }
        return con;
    }
}


