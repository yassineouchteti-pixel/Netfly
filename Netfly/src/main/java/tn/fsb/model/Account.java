package tn.fsb.model;

public class Account {
    private String email;
    private String password;
    private boolean has_active_subscription;
    private String username;
    private int user_id;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isHas_active_subscription() {
        return has_active_subscription;
    }

    public void setHas_active_subscription(boolean has_active_subscription) {
        this.has_active_subscription = has_active_subscription;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getUser_id() {
        return user_id;
    }


    public Account(String email, String password, String username, int user_id) {
        this.email = email;
        this.password = password;
        this.username = username;
        this.user_id = user_id;
        this.has_active_subscription = false;
    }
}
