package db;

public class DBConfig {

    public static final String URL = "jdbc:postgresql://<db-host>:5432/<db-name>";
    public static final String USER = "CHANGE_ME";
    public static final String PASSWORD = "CHANGE_ME";
    
    
	public static String getUrl() {
		return URL;
	}
	public static String getUser() {
		return USER;
	}
	public static String getPassword() {
		return PASSWORD;
	}

}
