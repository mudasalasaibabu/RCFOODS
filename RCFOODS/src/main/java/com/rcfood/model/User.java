package com.rcfood.model;

import java.util.Date;

public class User {
private int userId;
private String name;
private String email;
private long phoneNo;
private String address;
private String userName;
private String password;
private Role role;
private Date createDate;
private Date lastLogin;
public Role getRole() {
	return role;
}
public void setRole(Role role) {
	this.role = role;
}
public int getUserId() {
	return userId;
}
public void setUserId(int userId) {
	this.userId = userId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public long getPhoneNo() {
	return phoneNo;
}
public void setPhoneNo(long phoneNo) {
	this.phoneNo = phoneNo;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName = userName;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}

public Date getCreateDate() {
	return createDate;
}
public void setCreateDate(Date createDate) {
	this.createDate = createDate;
}
public Date getLastLogin() {
	return lastLogin;
}
public void setLastLogin(Date lastLogin) {
	this.lastLogin = lastLogin;
}
public User() {
//	super();
}
public User(int userId, String name, String email, long phoneNo, String address, String userName, String password,
		Role role, Date createDate, Date lastLogin) {
	//super();
	this.userId = userId;
	this.name = name;
	this.email = email;
	this.phoneNo = phoneNo;
	this.address = address;
	this.userName = userName;
	this.password = password;
	this.role = role;
	this.createDate = createDate;
	this.lastLogin = lastLogin;
}


}
