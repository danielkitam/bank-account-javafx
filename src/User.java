package src;

public class User {
    private String username;
    private String password;
    private String phone;
    private String email;
    private Account account;

    public User() {
    }

    public User(String username, String password, String phone, String email, double balance) {
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.email = email;
        this.account = new Account(username, balance);
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public Account getAccount() {
        return account;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
