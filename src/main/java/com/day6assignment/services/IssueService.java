package com.day6assignment.services;



import java.util.ArrayList;
import java.util.List;

import com.day6assignment.exceptions.EmptyTitleException;
import com.day6assignment.exceptions.InvalidSeverityException;
import com.day6assignment.models.Bug;
import com.day6assignment.models.Issue;

public class IssueService {

    private List<Issue> issues = new ArrayList<>();

    public void addIssue(Issue issue)
            throws EmptyTitleException,
            InvalidSeverityException {

        if (issue.getTitle() == null ||
                issue.getTitle().trim().isEmpty()) {

            throw new EmptyTitleException(
                    "Title cannot be empty");
        }

        if (issue instanceof Bug) {

            Bug bug = (Bug) issue;

            String severity = bug.getSeverity();

            if (!severity.equalsIgnoreCase("Low") &&
                    !severity.equalsIgnoreCase("Medium") &&
                    !severity.equalsIgnoreCase("High")) {

                throw new InvalidSeverityException(
                        "Severity must be Low, Medium or High");
            }
        }
        for (Issue i : issues) {

             if (i.getId() == issue.getId()) {

             throw new RuntimeException(
            "Duplicate ID not allowed"
          );
    }
}

        issues.add(issue);

        System.out.println("Task added successfully!");
    }

    public void displayAllIssues() {

        if (issues.isEmpty()) {
            System.out.println("No issues available.");
            return;
        }

        for (Issue issue : issues) {
            issue.displayDetails();
        }
    }

    public List<Issue> getIssuesByType(String type) {

        List<Issue> filtered = new ArrayList<>();

        for (Issue issue : issues) {

            if (issue.getType().equalsIgnoreCase(type)) {
                filtered.add(issue);
            }
        }

        return filtered;
    }
}