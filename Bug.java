package tracker;

import tracker.Enums.Severity;

public class Bug extends Issue {
    public Bug(String title, String desc, Severity severity) {
        super(title, desc, severity);
    }

    @Override
    public void display() {
        System.out.println("[BUG] ");
        super.display();
    }
}

