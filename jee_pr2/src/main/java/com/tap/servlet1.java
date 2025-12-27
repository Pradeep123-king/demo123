package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callservlet1")
public class servlet1 extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException
	{
		int N=Integer.parseInt(req.getParameter("N"));
		resp.setContentType("text/html");
		PrintWriter out=resp.getWriter();
		for(int i=1;i<=N;i++)
		{
			for(int j=1;j<=i;j++)
			{
				out.println("* ");
			}
			out.println("<br>");
		}
	}

}
