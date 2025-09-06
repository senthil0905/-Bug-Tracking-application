package tracker;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import tracker.Enums.*;

public class Project {
    private static final AtomicInteger ID_GEN = new AtomicInteger(200);

    private final int projectId;
    private String name;
    private String repoUrl;
    private final List<Issue> backlog;
    private final List<User> team;

    public Project(String name, String repoUrl) {
        this.projectId = ID_GEN.getAndIncrement();
        this.name = name;
        this.repoUrl = repoUrl;
        this.backlog = new ArrayList<>();
        this.team = new ArrayList<>();
    }

    public int getProjectId() { return projectId; }
    public String getName() { return name; }
    public String getRepoUrl() { return repoUrl; }

    public void addToTeam(User u) { team.add(u); }
    public void addIssue(Issue i) { backlog.add(i); }

    public List<Issue> listBySeverity(Severity severity) {
        List<Issue> out = new ArrayList<>();
        for (Issue i : backlog) if (i.getSeverity() == severity) out.add(i);
        return out;
    }

    public Map<Status, Long> statusSummary() {
        Map<Status, Long> map = new EnumMap<>(Status.class);
        for (Status s : Status.values()) map.put(s, 0L);
        for (Issue i : backlog) map.put(i.getStatus(), map.get(i.getStatus()) + 1);
        return map;
    }

    public void printDashboard() {
        System.out.println("=== Project: " + name + " (" + repoUrl + ") ===");
        System.out.println("Team size: " + team.size());
        System.out.println("Backlog size: " + backlog.size());
        backlog.forEach(Issue::display);
        System.out.println("====================\n");
    }
}
