
package OOP;

import java.util.PriorityQueue;

interface PriorityTaskExecutable {
    void execute();
}

abstract class ScheduledTask implements PriorityTaskExecutable,
        Comparable<ScheduledTask> {

    private String taskId;
    private int priority;
    private String status;

    public ScheduledTask(String taskId, int priority) {
        this.taskId = taskId;
        this.priority = priority;
        this.status = "PENDING";
    }

    public String getTaskId() {
        return taskId;
    }

    public int getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    protected void updateStatus(String status) {
        this.status = status;
    }

    public abstract String getTaskType();

    @Override
    public int compareTo(ScheduledTask other) {
        return Integer.compare(this.priority, other.priority);
    }
}

class EmailTask extends ScheduledTask {

    private String recipient;

    public EmailTask(String taskId, int priority, String recipient) {
        super(taskId, priority);
        this.recipient = recipient;
    }

    @Override
    public String getTaskType() {
        return "EMAIL";
    }

    @Override
    public void execute() {
        updateStatus("COMPLETED");

        System.out.println("Sending email to: " + recipient);
        System.out.println("Email task completed.");
    }
}

class ReportTask extends ScheduledTask {

    private String reportName;

    public ReportTask(String taskId, int priority, String reportName) {
        super(taskId, priority);
        this.reportName = reportName;
    }

    @Override
    public String getTaskType() {
        return "REPORT";
    }

    @Override
    public void execute() {
        updateStatus("COMPLETED");

        System.out.println("Generating report: " + reportName);
        System.out.println("Report task completed.");
    }
}

public class TaskPrioritySchedulerDemo {

    public static void main(String[] args) {

        PriorityQueue<ScheduledTask> taskQueue = new PriorityQueue<>();

        taskQueue.add(new EmailTask("TASK-001", 3, "customer@email.com"));
        taskQueue.add(new ReportTask("TASK-002", 1, "Monthly Sales"));
        taskQueue.add(new EmailTask("TASK-003", 2, "admin@email.com"));

        System.out.println("TASK SCHEDULER");
        System.out.println("----------------------");

        while (!taskQueue.isEmpty()) {

            ScheduledTask task = taskQueue.poll();

            System.out.println("\nProcessing: " + task.getTaskId());
            System.out.println("Task type: " + task.getTaskType());
            System.out.println("Priority: " + task.getPriority());

            task.execute();

            System.out.println("Status: " + task.getStatus());
        }

        System.out.println("\nAll tasks processed.");
    }
}
