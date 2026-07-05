import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/parameters")
public class parameters extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String password=request.getParameter("password");
		String age=request.getParameter("age");
		String date=request.getParameter("date");
		response(response,"Name:" +name);
		response(response,"Password:" +password);
		response(response,"Age:" +age);
		response(response,"Date:" +date);
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	private void response(HttpServletResponse response, String msg) throws IOException{
		PrintWriter out =response.getWriter();
		out.println("<html>");
		out.println("<head><title>Received Parameters</title></head>");
		//out.println("<body> align=\"center\">");
		out.println("<h3>"+ msg +"</h3");
		//out.println("</body>");
		out.println("</html>");
	}

}
