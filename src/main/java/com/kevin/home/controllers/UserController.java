package com.kevin.home.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;

import com.kevin.home.domain.User;
import com.kevin.home.service.UserDetailsServiceImpl;

import io.gatling.recorder.internal.bouncycastle.asn1.ocsp.Request;

@RestController
public class UserController {
	
	@Autowired
	UserDetailsServiceImpl userService;
	
	@RequestMapping({"/ums/user"})
	public List<User> user() {
		List<User> users = userService.getAllUser();
		return users;
	}
	
	@GetMapping("/ums/user/view")
	public ModelAndView showNewUserForm(@RequestParam(value = "data_index", required = false) Long dataIndex) {
	    ModelAndView modelAndView = new ModelAndView("ums/userForm");
	    User user = new User();
	    if(dataIndex != null) {
	    	user = userService.loadUserById(dataIndex);
		}
	    modelAndView.addObject("formData", user);
	    return modelAndView;
	}
	
	@PostMapping("/ums/user")
    public String saveUser(@ModelAttribute("formData") User user) {
        userService.saveUser(user);
        return "redirect:/ums/user"; 
    }
}
