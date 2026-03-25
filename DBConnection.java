import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            String url = "jdbc:sqlserver://LAPTOP-QPEUM736\\SQLEXPRESS:1433;"
                       + "databaseName=chatapp;"
                       + "encrypt=false;"
                       + "integratedSecurity=true";

            return DriverManager.getConnection(url);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}