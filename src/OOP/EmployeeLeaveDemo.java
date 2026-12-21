
package OOP;

interface LeaveApprovable {
    void approve();
    void reject();
}

abstract class EmployeeLeave {

    private final String employeeName;
    private final int requestedDays;
    private String status;

    public EmployeeLeave(String employeeName, int requestedDays) {

        if (employeeName == null || employeeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name is required.");
        }

        if (requestedDays < 1) {
            throw new IllegalArgumentException(
                    "Leave must be at least one day.");
        }

        this.employeeName = employeeName;
        this.requestedDays = requestedDays;
        this.status = "PENDING";
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getRequestedDays() {
        return requestedDays;
    }

    public String getStatus() {
        return status;
    }

    protected void setStatus(String status) {
        this.status = status;
    }

    public abstract String getLeaveType();
}

class VacationLeave extends EmployeeLeave {

    public VacationLeave(String name, int days) {
        super(name, days);
    }

    @Override
    public String getLeaveType() {
        return "Vacation Leave";
    }
}

class EmergencyLeave extends EmployeeLeave {

    public EmergencyLeave(String name, int days) {
        super(name, days);
    }

    @Override
    public String getLeaveType() {
        return "Emergency Leave";
    }
}

class LeaveEmployee {

    private final String name;
    private int availableCredits;

    public LeaveEmployee(String name, int availableCredits) {

        if (availableCredits < 0) {
            throw new IllegalArgumentException(
                    "Leave credits cannot be negative.");
        }

        this.name = name;
        this.availableCredits = availableCredits;
    }

    public String getName() {
        return name;
    }

    public int getAvailableCredits() {
        return availableCredits;
    }

    public boolean deductCredits(int days) {

        if (days > availableCredits) {
            return false;
        }

        availableCredits -= days;
        return true;
    }
}

class LeaveManager {

    public void processRequest(
            LeaveEmployee employee,
            EmployeeLeave request,
            boolean approved) {

        System.out.println("\nProcessing leave request...");
        System.out.println("Employee: " + employee.getName());
        System.out.println("Leave Type: " + request.getLeaveType());
        System.out.println("Requested Days: " + request.getRequestedDays());

        if (!employee.getName().equals(request.getEmployeeName())) {
            System.out.println("Status: REJECTED");
            System.out.println("Request does not belong to this employee.");
            return;
        }

        if (!approved) {
            System.out.println("Status: REJECTED");
            System.out.println("Leave request was not approved.");
            return;
        }

        if (!employee.deductCredits(request.getRequestedDays())) {
            System.out.println("Status: REJECTED");
            System.out.println("Insufficient leave credits.");
            return;
        }

        System.out.println("Status: APPROVED");
        System.out.println("Leave credits successfully deducted.");
    }
}

public class EmployeeLeaveDemo {

    public static void main(String[] args) {

        LeaveEmployee employee1 =
                new LeaveEmployee("Bryan", 10);

        LeaveEmployee employee2 =
                new LeaveEmployee("Alex", 3);

        EmployeeLeave request1 =
                new VacationLeave("Bryan", 5);

        EmployeeLeave request2 =
                new EmergencyLeave("Alex", 5);

        EmployeeLeave request3 =
                new VacationLeave("Bryan", 2);

        LeaveManager manager = new LeaveManager();

        manager.processRequest(employee1, request1, true);
        manager.processRequest(employee2, request2, true);
        manager.processRequest(employee1, request3, false);

        System.out.println("\n===== FINAL LEAVE BALANCES =====");

        System.out.println(employee1.getName() + ": "
                + employee1.getAvailableCredits() + " days");

        System.out.println(employee2.getName() + ": "
                + employee2.getAvailableCredits() + " days");
    }
}
