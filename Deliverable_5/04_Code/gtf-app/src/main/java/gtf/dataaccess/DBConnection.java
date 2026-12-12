package gtf.dataaccess;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class DBConnection {

    /**
     * Default constructor
     */
    private DBConnection() {
    }

    /**
     * 
     */
    private static Connection conn;

    /**
     * @return
     */
    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Properties p = new Properties();
                try (InputStream in = DBConnection.class.getResourceAsStream("/db.properties")) {
                    if (in != null) p.load(in);
                }
                // Windows integrated authentication: no user name and no password anywhere
                String url = "jdbc:sqlserver://" + p.getProperty("server", "localhost") + ":" + p.getProperty("port", "1433")
                        + ";databaseName=" + p.getProperty("database", "GreenTowerFarms") + ";integratedSecurity=true;encrypt=false";
                conn = DriverManager.getConnection(url);
            }
            return conn;
        } catch (SQLException | IOException e) {
            throw new IllegalStateException("The GreenTowerFarms database cannot be reached: " + e.getMessage(), e);
        }
    }

}