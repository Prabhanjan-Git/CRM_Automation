package db;

import java.sql.Connection;
import java.sql.DriverManager;

import utils.LoggerUtils;


public class DBManager {

    private static ThreadLocal<Connection> threadConnection = new ThreadLocal<>();
    
    
    
    /*
 	* this function is used to create the connection with the db
 	*/
    public static Connection getConnection() {

        try {
            if (threadConnection.get() == null || threadConnection.get().isClosed()) {

                Connection conn = DriverManager.getConnection(
                        DBConfig.URL,
                        DBConfig.USER,
                        DBConfig.PASSWORD
                );

                threadConnection.set(conn);

                LoggerUtils.info("Thread: " + Thread.currentThread().getId()
                        + " | DB Connection Created");
            }

        } catch (Exception e) {
            throw new RuntimeException("DB Connection failed", e);
        }

        return threadConnection.get();
    }
    
    
    
    /*
     * this function is used to close the db connection
     */
    public static void closeConnection() {

        try {
            Connection conn = threadConnection.get();

            if (conn != null && !conn.isClosed()) {
                conn.close();
                threadConnection.remove();

                LoggerUtils.info("Thread: " + Thread.currentThread().getId()
                        + " | DB Connection Closed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
