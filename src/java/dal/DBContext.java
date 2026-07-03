/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.util.Properties;
/**
 *
 * @author HPC
 */
public class DBContext {

    protected Connection connection;

    public DBContext() {
        try {
            Properties properties = new Properties();

            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("ConnectDB.properties");

            if (inputStream == null) {
                throw new RuntimeException("ConnectDB.properties not found");
            }

            properties.load(inputStream);

            String serverName = properties.getProperty("serverName");
            String databaseName = properties.getProperty("databaseName");
            String portNumber = properties.getProperty("portNumber");
            String user = properties.getProperty("user");
            String password = properties.getProperty("password");
            String encrypt = properties.getProperty("encrypt");
            String trustServerCertificate = properties.getProperty("trustServerCertificate");

            String url = "jdbc:sqlserver://" + serverName + ":" + portNumber
                    + ";databaseName=" + databaseName
                    + ";encrypt=" + encrypt
                    + ";trustServerCertificate=" + trustServerCertificate;

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            connection = DriverManager.getConnection(url, user, password);

        } catch (IOException | ClassNotFoundException | RuntimeException | SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed: " + e.getMessage());
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
