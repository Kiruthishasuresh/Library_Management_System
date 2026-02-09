package com.wipro.book.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.wipro.book.bean.BookBean;

/**
 * Servlet implementation class viewServlet
 */
@WebServlet("/viewServlet")
public class viewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession();
		BookBean bb=(BookBean)session.getAttribute("book");
		out.print("<html><body>");
		out.print("Book_ISBN"+bb.getIsbn());
		out.print("</br>book_title:"+bb.getBookName());
		out.print("</br>Author Name"+bb.getAuthor().getAuthorName());
		out.print("</br>Contact"+bb.getAuthor().getContactNo());
		out.print("</br>BookType"+bb.getBookType());
		out.print("</br>BookCost"+bb.getCost());
		
		
		
		
		
		out.print("<table border='1' cellpadding='10'>");
		out.print("<tr>");
		out.print("<th>Book ISBN</th>");
		out.print("<th>Book Title</th>");
		out.print("<th>Author Name</th>");
		out.print("<th>Contact</th>");
		out.print("<th>Book Type</th>");
		out.print("<th>Book Cost</th>");
		out.print("</tr>");
		out.print("<tr>");
		out.print("<td>" + bb.getIsbn() + "</td>");
		out.print("<td>" + bb.getBookName() + "</td>");
		out.print("<td>" + bb.getAuthor().getAuthorName() + "</td>");
		out.print("<td>" + bb.getAuthor().getContactNo() + "</td>");
		out.print("<td>" + bb.getBookType() + "</td>");
		out.print("<td>" + bb.getCost() + "</td>");
		out.print("</tr>");
		out.print("</table>");
		out.print("</body></html>");
		
		
		
	}

}
