package in.thiru.servletsapi;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class FirstServlet implements Servlet {

	@Override
	public void destroy() {
		System.out.println("Destroy method");
		
	}

	@Override
	public ServletConfig getServletConfig() {
		System.out.println("getServletConfig method");
		return null;
	}

	@Override
	public String getServletInfo() {
		System.out.println("getServletInfo method");
		return null;
	}

	@Override
	public void init(ServletConfig arg0) throws ServletException {
		System.out.println("init method");
		
	}

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		
		System.out.println("service method");
		resp.getWriter().write("Getting the response from the service method");
		
	}

}
