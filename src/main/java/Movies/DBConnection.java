package Movies;

import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
		private static final String URL="jdbc:oracle:thin:@localhost:1521:xe";
		private static final String USER="system";
		private static final String PASS="hello";
      static {
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
	}catch(Exception e) {
		e.printStackTrace();
		
	}
}
      public static java.sql.Connection getConnection() throws SQLException{
    	  return DriverManager.getConnection(URL,USER,PASS);
	
}

	}


