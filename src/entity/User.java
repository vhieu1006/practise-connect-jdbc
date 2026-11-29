package entity;

public class User {
private int id;
private String name;
private String account;
private String password;
private String gender;
private String country;

//For register 
public User(String name ,String account,String password,String gender,String country) {
	this.name=name;
	this.account=account;
	this.password=password;
	this.gender=gender;
	this.country=country;
}
//For login
public User(String account,String password) {
	this.account=account;
	this.password=password;
}
//for update
public User(int id,String name ,String account,String password,String gender,String country) {
	this.id=id;
	this.name=name;
	this.account=account;
	this.password=password;
	this.gender=gender;
	this.country=country;
}


public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getAccount() {
	return account;
}

public void setAccount(String account) {
	this.account = account;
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

public String getCountry() {
	return country;
}

public void setCountry(String country) {
	this.country = country;
}

}
