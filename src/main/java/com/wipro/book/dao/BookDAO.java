package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;
public class BookDAO {
	Connection connection=DBUtil.getDBConnection();
	public int createBook(BookBean bookBean) {
		try {
			String query="select * from author_tbl where author_code=?";
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setInt(1,bookBean.getAuthor().getAuthorcode());
			ResultSet rs=ps.executeQuery();
			if(!rs.next()) {
				query="insert into author_tbl values(?,?,?)";
				PreparedStatement ps1=connection.prepareStatement(query);
				ps1.setInt(1,bookBean.getAuthor().getAuthorcode());
				ps1.setString(2,bookBean.getAuthor().getAuthorName());
				ps1.setDouble(3,bookBean.getAuthor().getContactNo());
				ps1.executeUpdate();
			}
		    String query1="insert into book_tbl values(?,?,?,?,?)";
		    PreparedStatement ps2;
			ps2 = connection.prepareStatement(query1);
			ps2.setString(1,bookBean.getIsbn());
			ps2.setString(2,bookBean.getBookName());
			ps2.setInt(4,bookBean.getAuthor().getAuthorcode());
			ps2.setString(3,String.valueOf(bookBean.getBookType()));
			ps2.setFloat(5,bookBean.getCost());
			int isadd=ps2.executeUpdate();
			
			if(isadd>0) {
				return 1;
			}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			return 0;
		
	}
	
public BookBean fetchBook(String isbn) {
	BookBean fetchBook=null;
	String query="select * from book_tbl,author_tbl where ISBN=?";
	PreparedStatement ps;
	try {
		ps = connection.prepareStatement(query);
		ps.setString(1,isbn);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			
			fetchBook=new BookBean();
			fetchBook.setIsbn(rs.getString(1));
			fetchBook.setBookName(rs.getString(2));
			fetchBook.setBookType(rs.getString(3).charAt(0));
			fetchBook.setAuthor(new AuthorDAO().getAuthor(rs.getInt(4)));
			fetchBook.setCost(rs.getFloat(5));
			return fetchBook;
		}
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
	return null;
	
}

}
