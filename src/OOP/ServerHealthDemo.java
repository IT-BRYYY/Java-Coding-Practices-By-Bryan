package OOP;

abstract class MonitoredServer {
    private String serverName;
    private int resourceUsage;

    public MonitoredServer(String serverName, int resourceUsage) {
        this.serverName = serverName;
        this.resourceUsage = resourceUsage;
    }

    public String getServerName() {
        return serverName;
    }

    public int getResourceUsage() {
        return resourceUsage;
    }

    protected void setResourceUsage(int resourceUsage) {
        this.resourceUsage = resourceUsage;
    }

    public abstract boolean isHealthy();

    public void displayStatus() {
        System.out.println("Server: " + serverName);
        System.out.println("Resource Usage: " + resourceUsage + "%");
        System.out.println("Healthy: " + isHealthy());
    }
}

interface RestartableServer {
    void restart();
}

class ApplicationServer extends MonitoredServer
        implements RestartableServer {

    public ApplicationServer(String serverName, int resourceUsage) {
        super(serverName, resourceUsage);
    }

    @Override
    public boolean isHealthy() {
        return getResourceUsage() <= 80;
    }

    @Override
    public void restart() {
        setResourceUsage(10);
        System.out.println("Application server restarted.");
    }
}

class DatabaseServer extends MonitoredServer {

    public DatabaseServer(String serverName, int resourceUsage) {
        super(serverName, resourceUsage);
    }

    @Override
    public boolean isHealthy() {
        return getResourceUsage() <= 90;
    }
}

public class ServerHealthDemo {
    public static void main(String[] args) {

        MonitoredServer[] servers = {
                new ApplicationServer("Backend Server", 95),
                new DatabaseServer("PostgreSQL Server", 75),
                new DatabaseServer("Reporting Database", 96)
        };

        for (MonitoredServer server : servers) {

            server.displayStatus();

            if (!server.isHealthy()) {

                System.out.println("Warning: Unhealthy server.");

                if (server instanceof RestartableServer) {

                    RestartableServer restartable =
                            (RestartableServer) server;

                    restartable.restart();

                    System.out.println("After Restart:");
                    server.displayStatus();

                } else {
                    System.out.println("Manual intervention required.");
                }
            }

            System.out.println();
        }
    }
}