
import java.sql.DriverManager;

import com.sun.jdi.connect.spi.Connection;
	public class connectionEs {
	public static void main(String[] args) {
		try {
			Class.forName("org.h2.Driver");
			Connection con=(Connection) DriverManager.getConnection("jdbc:h2:tcp://localhost/~/test","sa","");
			System.out.println("Connection Established");
			}catch(Exception e) {
				System.out.println("Connection Not Established");
			}
	}
	}