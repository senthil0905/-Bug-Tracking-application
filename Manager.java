package tracker;

import tracker.Enums.Role;

public class Manager extends User {
    private int approvalLimit;

    public Manager(int id, String name, String email, int approvalLimit) {
        super(id, name, Role.MANAGER, email);
        this.approvalLimit = approvalLimit;
    }

    public int getApprovalLimit() { return approvalLimit; }
    public void setApprovalLimit(int limit) { this.approvalLimit = limit; }

    // Override display
    @Override
    public void display() {
        System.out.println("Manager #" + getId() + " - " + getName() +
                " | Email: " + getEmail() +
                " | Approval Limit: " + approvalLimit);
    }

    public boolean approve(int amount) {
        return amount <= approvalLimit;
    }
}
