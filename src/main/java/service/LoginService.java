package service;

public class LoginService {

    public boolean login(String username, String password) {

        if (username == null || password == null) return false;
        if (username.isEmpty() || password.isEmpty()) return false;


        return username.equals("admin") && password.equals("password");
    }
}