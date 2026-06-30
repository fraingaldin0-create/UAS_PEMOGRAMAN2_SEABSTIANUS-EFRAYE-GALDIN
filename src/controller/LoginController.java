package controller;

import dao.LoginDAO;
import model.User;

public class LoginController {
    private LoginDAO dao = new LoginDAO();

    public User login(String username, String password) {
        return dao.login(username, password);
    }
}