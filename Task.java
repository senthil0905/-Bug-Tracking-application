package tracker;

import tracker.Enums.Severity;

public class Task extends Issue {
    public Task(String title, String desc, Severity severity) {
        super(title, desc, severity);
    }

    @Override
    public void display() {
        System.out.println("[TASK] ");
        super.display();
    }
}

