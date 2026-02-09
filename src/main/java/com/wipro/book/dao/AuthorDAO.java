package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {
	
    public AuthorBean getAuthor(int authorCode) {
    	Connection connection=DBUtil.getDBConnection();
		String query="select * from author_tbl where author_code=?";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setInt(1, authorCode);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				AuthorBean author=new AuthorBean();
				author.setAuthorcode(rs.getInt("author_code"));
				author.setAuthorName(rs.getString("author_name"));
				author.setContactNo(rs.getLong("contact_no"));
				return author;
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return null;
		
	}
public AuthorBean getAuthor(String authorName) {
		
		String query="select * from author_tbl where author_name=?";
		try {
			Connection connection=DBUtil.getDBConnection();
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setString(1, authorName);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				AuthorBean author=new AuthorBean();
				author.setAuthorcode(rs.getInt("author_code"));
				author.setAuthorName(rs.getString("author_name"));
				author.setContactNo(rs.getLong("contact_no"));
				return author;
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return null;
		
	}

}
