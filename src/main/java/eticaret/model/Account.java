package eticaret.model;

public abstract class Account {
    private final String id, name, email;
    private String password;

    protected Account(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setPassword(String password) { this.password = password; }
    public boolean checkPassword(String input) { return password.equals(input); }
    public boolean matches(String idOrEmail) {
        return id.equalsIgnoreCase(idOrEmail) || email.equalsIgnoreCase(idOrEmail);
    }
}
