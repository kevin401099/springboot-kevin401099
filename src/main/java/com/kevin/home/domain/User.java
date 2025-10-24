package com.kevin.home.domain;

import org.hibernate.annotations.Comment;

import com.kevin.home.master.MasterDomain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "t_ums_user")
public class User extends MasterDomain{
	
	@Column (name = "login", length = 20)
	@Comment("Login")
	private String login;
	@Column (name = "password", length = 50)
	@Comment("Password")
    private String password;
	@Column (name = "IS_ACTIVE")
	@Comment("is active status")
    private boolean isActive;
    
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	
}
