package tracker;

import tracker.Enums.*;

public class TrackerAppMain {
    public static void main(String[] args) {
        TrackerService service = new TrackerService();

        // Create users
        User qa = new User(1, "Alice", Role.QA, "alice@company.com");
        User dev = new User(2, "Bob", Role.DEV, "bob@company.com");
        Manager mgr = new Manager(3, "Carol", "carol@company.com", 5000);

        // Create project
        Project proj = service.createProject("Payment System", "github.com/");
        proj.addToTeam(qa);
        proj.addToTeam(dev);
        proj.addToTeam(mgr);

        // Create issues
        Issue bug1 = service.createIssue(proj, IssueType.BUG, "NullPointer on checkout",
                "App crashes when clicking checkout", Severity.CRITICAL);
        Issue task1 = service.createIssue(proj, IssueType.TASK, "Refactor login module",
                "Cleanup old authentication logic", Severity.MEDIUM);

        // Assign & update
        service.assignIssue(bug1, dev);
        service.changeStatus(bug1, Status.IN_PROGRESS);
        service.assignIssue(task1, qa);

        // Dashboard
        proj.printDashboard();

        // Severity report
        service.printSeverityReport(proj, Severity.CRITICAL);
    }
}
