/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationaccount;

/**
 *
 * @author Student
 */
class Login_User {
    
    private String userName;
    private String Password;
    private String Number;

    // VALIDATION 
    public boolean checkUserName(String userName) {
        return userName.contains("_") && userName.length() <= 5;
    }

    public boolean checkPassword(String Password) {
        return Password.length() >= 8 &&
               Password.matches(".[A-Z].") &&
               Password.matches(".\\d.") &&
               Password.matches(".[^a-zA-Z0-9].");
    }

    public boolean checkCellPhoneNumber(String Number) {
        return Number.matches("^\\+27\\d{9}$");
    }

    // REGISTER
    public String registerUser(String username, String Password, String number) {

        if (!checkUserName(username)) {
            return "Invalid username";
        }

        if (!checkPassword(Password)) {
            return "Invalid password";
        }

        if (!checkCellPhoneNumber(number)) {
            return "Invalid phone number";
        }

        this.userName = username;
        this.Password = Password;
        this.Number = number;

        return "User successfully registered!";
    }

    // LOGIN 
    public String loginUser(String username, String password) {

        if (this.userName == null) {
            return "User not registered";
        }

        if (this.userName.equals(username) && this.Password.equals(password)) {
            return "Welcome " + username + ", it is great to see you again!";
        }

        return "Username or password incorrect";
    }
}


    

