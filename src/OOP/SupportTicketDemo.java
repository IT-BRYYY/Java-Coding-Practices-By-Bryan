
package OOP;

import java.util.ArrayList;

interface Assignable {
    boolean assignTo(SupportAgent agent);
}

abstract class SupportTicket implements Assignable {

    private String ticketId;
    private String customerName;
    private String issue;
    private String status;
    private SupportAgent assignedAgent;

    public SupportTicket(String ticketId, String customerName,
                         String issue) {

        this.ticketId = ticketId;
        this.customerName = customerName;
        this.issue = issue;
        this.status = "OPEN";
        this.assignedAgent = null;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getIssue() {
        return issue;
    }

    public String getStatus() {
        return status;
    }

    public SupportAgent getAssignedAgent() {
        return assignedAgent;
    }

    protected void updateStatus(String status) {
        this.status = status;
    }

    public abstract String getCategory();

    @Override
    public boolean assignTo(SupportAgent agent) {

        if (agent == null) {
            System.out.println("Invalid support agent.");
            return false;
        }

        if (!status.equals("OPEN")) {
            System.out.println("Ticket is not available for assignment.");
            return false;
        }

        if (!agent.canHandle(getCategory())) {
            System.out.println("Agent cannot handle this ticket category.");
            return false;
        }

        if (!agent.acceptTicket()) {
            System.out.println("Agent has reached maximum ticket capacity.");
            return false;
        }

        assignedAgent = agent;
        updateStatus("ASSIGNED");

        return true;
    }

    public void closeTicket() {

        if (!status.equals("ASSIGNED")) {
            System.out.println("Only assigned tickets can be closed.");
            return;
        }

        assignedAgent.completeTicket();
        updateStatus("CLOSED");

        System.out.println("Ticket " + ticketId + " closed.");
    }
}

class TechnicalTicket extends SupportTicket {

    public TechnicalTicket(String id, String customer, String issue) {
        super(id, customer, issue);
    }

    @Override
    public String getCategory() {
        return "TECHNICAL";
    }
}

class BillingTicket extends SupportTicket {

    public BillingTicket(String id, String customer, String issue) {
        super(id, customer, issue);
    }

    @Override
    public String getCategory() {
        return "BILLING";
    }
}

class SupportAgent {

    private String agentName;
    private String specialization;
    private int activeTickets;
    private int maximumTickets;

    public SupportAgent(String agentName, String specialization,
                        int maximumTickets) {

        if (maximumTickets <= 0) {
            throw new IllegalArgumentException(
                    "Maximum tickets must be greater than zero."
            );
        }

        this.agentName = agentName;
        this.specialization = specialization;
        this.maximumTickets = maximumTickets;
        this.activeTickets = 0;
    }

    public String getAgentName() {
        return agentName;
    }

    public int getActiveTickets() {
        return activeTickets;
    }

    public boolean canHandle(String category) {
        return specialization.equals(category);
    }

    public boolean acceptTicket() {

        if (activeTickets >= maximumTickets) {
            return false;
        }

        activeTickets++;
        return true;
    }

    public void completeTicket() {

        if (activeTickets > 0) {
            activeTickets--;
        }
    }
}

public class SupportTicketDemo {

    public static void main(String[] args) {

        SupportAgent technician =
                new SupportAgent("Alex", "TECHNICAL", 2);

        SupportAgent billingAgent =
                new SupportAgent("Sarah", "BILLING", 2);

        ArrayList<SupportTicket> tickets = new ArrayList<>();

        tickets.add(new TechnicalTicket(
                "TKT-001", "Bryan", "Application login problem"
        ));

        tickets.add(new BillingTicket(
                "TKT-002", "Mark", "Incorrect invoice amount"
        ));

        tickets.add(new TechnicalTicket(
                "TKT-003", "John", "Application crashes"
        ));

        for (SupportTicket ticket : tickets) {

            System.out.println("\nTicket: " + ticket.getTicketId());
            System.out.println("Customer: " + ticket.getCustomerName());
            System.out.println("Category: " + ticket.getCategory());

            SupportAgent selectedAgent;

            if (ticket.getCategory().equals("TECHNICAL")) {
                selectedAgent = technician;
            } else {
                selectedAgent = billingAgent;
            }

            if (ticket.assignTo(selectedAgent)) {
                System.out.println("Assigned to: "
                        + selectedAgent.getAgentName());
            }

            System.out.println("Status: " + ticket.getStatus());
        }

        System.out.println("\n--- AGENT CAPACITY ---");

        System.out.println("Alex active tickets: "
                + technician.getActiveTickets());

        System.out.println("Sarah active tickets: "
                + billingAgent.getActiveTickets());

        System.out.println("\n--- CLOSING A TICKET ---");

        tickets.get(0).closeTicket();

        System.out.println("Alex active tickets: "
                + technician.getActiveTickets());
    }
}
