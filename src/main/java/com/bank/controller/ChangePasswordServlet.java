package com.bank.controller;

import java.io.IOException;

import com.bank.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/changePassword")
public class ChangePasswordServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	UserService userService=new UserService();

	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse resp)
			throws ServletException,IOException{

		int userId=Integer.parseInt(req.getParameter("userId"));

		String password=req.getParameter("password");

		boolean status=userService.changePassword(userId,password);

		if(status){

			req.setAttribute("message",
					"Password Changed Successfully");

		}else{

			req.setAttribute("message",
					"Password Change Failed");

		}

		req.setAttribute("user",
				userService.getUserById(userId));

		req.getRequestDispatcher("user/profile.jsp")
		.forward(req, resp);

	}

}