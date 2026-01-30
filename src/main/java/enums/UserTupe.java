package enums;

public enum UserTupe {
    STANDARD_USER("tomsmith", "SuperSecretPassword!"),
    LOCKED_OUT_USER("locked_out", "password123"),
    INVALID_USER("wrong_user", "wrong_pass");

    private final String username;
    private final String password;

    UserTupe(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

