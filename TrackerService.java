package tracker;

import java.util.*;
import tracker.Enums.*;

public class TrackerService {
    private Map<Integer, Project> projects = new HashMap<>();

    public Project createProject(String name, String repoUrl) {
        Project p = new Project(name, repoUrl);
        projects.put(p.getProjectId(), p);
        return p;
    }

    // Method overloading: with tags/attachments
    public Issue createIssue(Project p, IssueType type, String title, String desc, Severity sev) {
        Issue i = (type == IssueType.BUG)
                ? new Bug(title, desc, sev)
                : new Task(title, desc, sev);
        p.addIssue(i);
        return i;
    }

    public Issue createIssue(Project p, IssueType type, String title, String desc,
                             Severity sev, List<String> attachments, List<String> tags) {
        Issue i = createIssue(p, type, title, desc, sev);
        for (String att : attachments) i.addAttachment(att);
        for (String tag : tags) i.addTag(tag);
        return i;
    }

    public void assignIssue(Issue i, User u) {
        i.assignTo(u);
    }

    public void changeStatus(Issue i, Status s) {
        i.changeStatus(s);
    }

    public void printSeverityReport(Project p, Severity sev) {
        List<Issue> issues = p.listBySeverity(sev);
        System.out.println("=== Issues with severity " + sev + " ===");
        issues.forEach(Issue::display);
    }
}
