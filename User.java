package tracker;

import tracker.Enums.Role;

public class User {
    private int id;
    private String name;
    private Role role;
    private String email;

    public User(int id, String name, Role role, String email) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Role getRole() { return role; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setRole(Role role) { this.role = role; }
    public void setEmail(String email) { this.email = email; }

    public void display() {
        System.out.println("User #" + id + " - " + name + " (" + role + ")");
    }
}

