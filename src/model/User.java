package model;

import java.util.UUID;

public class User extends BaseModel {
    String name;
    String password;
    String email;
    Double balance;
    String role;
    String phoneNumber;
    Boolean endTime;
    public User() {

    }
    public User(String name,  String phoneNumber,String password, String email, Double balance,String role,Boolean endTime) {
        this.name = name;
        this.password = password;
        this.email = email;
        this.balance = balance;
        this.role = role;
        this.phoneNumber = phoneNumber;
        this.endTime=endTime;
    }

    public Boolean getEndTime() {
        return endTime;
    }

    public void setEndTime(Boolean endTime) {
        this.endTime = endTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "Id=" + Id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + balance +
                ", role='" + role + '\'' +
                '}';
    }
}
