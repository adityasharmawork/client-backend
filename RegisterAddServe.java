package master;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import master.dao.RegisterDao;
import master.dto.RegisterDto;

/**
 * Servlet implementation class RegisterAddServe
 */
@WebServlet("/RegisterAddServe")
public class RegisterAddServe extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		String name=request.getParameter("name");
		String cid=request.getParameter("cid");
		String pass=request.getParameter("pass");
		

		CustomerDto cdto = new CustomerDto();
		cdto.setName(name);
		cdto.setCid(cid);
		cdto.setPass(pass);
		
		CustomerDao cdao=new CustomerDao();
		cdao.insertData(cdto);
		
		response.sendRedirect("LoginClient.jsp");
	}

}
