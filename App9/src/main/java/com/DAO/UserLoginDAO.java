package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bean.UserBean;

public class UserLoginDAO
{
	public UserBean checkLogin(String username, String password)
	{
		UserBean ub = null;
		
		
		try
		{
			Connection con = DBConnection.getCon();
			PreparedStatement pstmt = con.prepareStatement("select * from registration where USERNAME=? and PASSWORD=?");
			
			pstmt.setString(1, username);
			pstmt.setString(2, password);
		
			
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next())
			{
				ub = new UserBean();
				ub.setUserName(rs.getString(1));
				ub.setPassword(rs.getString(2));
				ub.setFirstName(rs.getString(3));
				ub.setLastName(rs.getString(4));
				ub.setMailId(rs.getString(5));
				ub.setPhone(rs.getString(6));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return ub;
	}
}
