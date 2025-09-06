package tracker;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import tracker.Enums.*;

public class Issue {
    private static final AtomicInteger ID_GEN = new AtomicInteger(100);

    private final int issueId;
    private String title;
    private String description;
    private Severity severity;
    private Status status;
    private User assignee;
    private List<String> attachments;
    private List<String> tags;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Issue(String title, String desc, Severity severity) {
        this.issueId = ID_GEN.getAndIncrement();
        this.title = title;
        this.description = desc;
        this.severity = severity;
        this.status = Status.NEW;
        this.assignee = null;
        this.attachments = new ArrayList<>();
        this.tags = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public int getIssueId() { return issueId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; this.updatedAt = LocalDateTime.now(); }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; this.updatedAt = LocalDateTime.now(); }
    public Severity getSeverity() { return severity; }
    public void setSeverity(Severity severity) { this.severity = severity; this.updatedAt = LocalDateTime.now(); }
    public Status getStatus() { return status; }
    public User getAssignee() { return assignee; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void assignTo(User u) {
        this.assignee = u;
        this.updatedAt = LocalDateTime.now();
    }

    public void changeStatus(Status newStatus) {
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }

    public void addAttachment(String file) {
        attachments.add(file);
        this.updatedAt = LocalDateTime.now();
    }

    public void addTag(String tag) {
        tags.add(tag);
        this.updatedAt = LocalDateTime.now();
    }

    public void display() {
        System.out.println("[Issue #" + issueId + "] " + title +
                " | Severity: " + severity +
                " | Status: " + status +
                " | Assignee: " + (assignee != null ? assignee.getName() : "Unassigned") +
                " | Created: " + createdAt +
                " | Updated: " + updatedAt);
    }
}
