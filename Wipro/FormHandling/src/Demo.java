import java.beans.Statement;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/databaseServlet")
public class Demo extends HttpServlet {
private static final long serialVersionUID = 1L;
Connection con;
PreparedStatement ps;
Statement st;
ResultSet rs;
public void init(ServletConfig config)throws ServletException{
try {
	Class.forName("org.h2.Driver");
	con=DriverManager.getConnection("jdbc:h2:tcp://localhost/~/test" ,"sa","");
	System.out.println("Connected Successfully");
	}
catch(Exception e1) {
	System.out.println(e1);
	}
}
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
}

}