package com.example.citycyclerentals.Classes;

import android.graphics.Bitmap;

public class UserClass {
    private int UserID;
    private Bitmap ProfileImage;
    private String UserFullName;
    private String UserEmail;
    private String UserPassword;

    public UserClass () {}

    public UserClass(int userID, Bitmap profileImage, String userFullName, String userEmail, String userPassword) {
        UserID = userID;
        ProfileImage = profileImage;
        UserFullName = userFullName;
        UserEmail = userEmail;
        UserPassword = userPassword;
    }

    public UserClass(Bitmap profileImage, String userFullName, String userEmail, String userPassword) {
        ProfileImage = profileImage;
        UserFullName = userFullName;
        UserEmail = userEmail;
        UserPassword = userPassword;
    }

    public UserClass(String userEmail, String userPassword) {
        UserEmail = userEmail;
        UserPassword = userPassword;
    }

    public int getUserID() {
        return UserID;
    }

    public void setUserID(int userID) {
        UserID = userID;
    }

    public Bitmap getProfileImage() {
        return ProfileImage;
    }

    public void setProfileImage(Bitmap profileImage) {
        ProfileImage = profileImage;
    }

    public String getUserFullName() {
        return UserFullName;
    }

    public void setUserFullName(String userFullName) {
        UserFullName = userFullName;
    }

    public String getUserEmail() {
        return UserEmail;
    }

    public void setUserEmail(String userEmail) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";

        if (userEmail != null && userEmail.matches(emailRegex)) {
            UserEmail = userEmail;
        } else {
            throw new IllegalArgumentException("Dear Customer, You have Entered an Invalid Email Address!");
        }
    }

    public String getUserPassword() {
        return UserPassword;
    }

    public void setUserPassword(String userPassword) {
        UserPassword = userPassword;
    }
}