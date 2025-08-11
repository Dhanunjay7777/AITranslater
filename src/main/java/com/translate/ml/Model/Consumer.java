package com.translate.ml.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer")
public class Consumer 
{
	@Id
    @Column(name = "userid",nullable = false,length = 50)
    public Long userid;
	
	@Column(name = "username", nullable = false, unique = true,length=60)
    public String username;
    
    @Column(name = "email", nullable = false, unique = true,length=60)
    public String email;
    
    @Column(name = "fullname", nullable = false,length=100)
    public String name;

    @Column(name = "password", nullable = false,length=100)
    public String password;
    
    @Column(name = "gender",nullable=false,length=20)
    public String gender;
    
    @Column(name = "contactno",nullable=false,length=20)
    public String contactno;

    @Column(name = "profileurl",nullable = false,unique = true)
    public String profileurl;

    @Column(name = "dob",nullable=false,length=15)
    public String dateOfBirth;

    @Column(name = "user_role", nullable = false,length=20)
    public String userRole;
    
	@Column(name="updates",nullable=false,length=10)
    public String updates;
	
	@Column(name="terms",nullable=false,length=10)
    public String terms;
    
    @Column(name = "email_valid", nullable = false,length=20)
    public String email_valid;

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getContactno() {
		return contactno;
	}

	public void setContactno(String contactno) {
		this.contactno = contactno;
	}

	public String getProfileurl() {
		return profileurl;
	}

	public void setProfileurl(String profileurl) {
		this.profileurl = profileurl;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}



	public String getEmail_valid() {
		return email_valid;
	}

	public void setEmail_valid(String email_valid) {
		this.email_valid = email_valid;
	}

	public String getUpdates() {
		return updates;
	}

	public void setUpdates(String updates) {
		this.updates = updates;
	}

	public String getTerms() {
		return terms;
	}

	public void setTerms(String terms) {
		this.terms = terms;
	}
    
	
}
