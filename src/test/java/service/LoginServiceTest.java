package service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class LoginServiceTest {

    @Test
    void 正常ログイン() {
        LoginService service = new LoginService();
        assertTrue(service.login("admin", "password"));
    }

    @Test
    void 異常ログイン() {
        LoginService service = new LoginService();
        assertFalse(service.login("admin", "9999"));
    }
}