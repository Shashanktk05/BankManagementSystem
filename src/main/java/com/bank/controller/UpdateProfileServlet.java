package com.bank.controller;

import java.io.IOException;

import com.bank.dto.UserDTO;
import com.bank.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	UserService userService=new UserService();

	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse resp)
			throws ServletException,IOException{

		UserDTO user=new UserDTO();

		user.setUserId(Integer.parseInt(req.getParameter("userId")));
		user.setFullName(req.getParameter("fullName"));
		user.setPhone(req.getParameter("phone"));

		boolean status=userService.updateUser(user);

		if(status){

			req.setAttribute("message","Profile Updated Successfully");

		}else{

			req.setAttribute("message","Profile Update Failed");

		}

		req.setAttribute("user",
				userService.getUserById(user.getUserId()));

		req.getRequestDispatcher("user/profile.jsp")
		.forward(req, resp);

	}

}