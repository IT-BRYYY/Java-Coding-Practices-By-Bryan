
package OOP;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

interface ConnectionPoolOperations {
    DatabaseConnection acquire();
    boolean release(DatabaseConnection connection);
}

abstract class DatabaseConnection {

    private String connectionId;
    private boolean inUse;

    public DatabaseConnection(String connectionId) {
        this.connectionId = connectionId;
        this.inUse = false;
    }

    public String getConnectionId() {
        return connectionId;
    }

    public boolean isInUse() {
        return inUse;
    }

    public void markInUse() {
        inUse = true;
    }

    public void markAvailable() {
        inUse = false;
    }

    public abstract String getDatabaseType();
}

class PostgreSQLConnection extends DatabaseConnection {

    public PostgreSQLConnection(String connectionId) {
        super(connectionId);
    }

    @Override
    public String getDatabaseType() {
        return "PostgreSQL";
    }
}

class DatabaseConnectionPool implements ConnectionPoolOperations {

    private ArrayList<DatabaseConnection> allConnections;
    private Queue<DatabaseConnection> availableConnections;
    private int maximumConnections;
    private int connectionCounter;

    public DatabaseConnectionPool(int maximumConnections) {

        if (maximumConnections <= 0) {
            throw new IllegalArgumentException(
                    "Maximum connections must be greater than zero."
            );
        }

        this.maximumConnections = maximumConnections;
        this.connectionCounter = 0;

        allConnections = new ArrayList<>();
        availableConnections = new ArrayDeque<>();
    }

    @Override
    public DatabaseConnection acquire() {

        if (!availableConnections.isEmpty()) {

            DatabaseConnection connection =
                    availableConnections.poll();

            connection.markInUse();

            System.out.println("Reusing connection: "
                    + connection.getConnectionId());

            return connection;
        }

        if (allConnections.size() < maximumConnections) {

            connectionCounter++;

            DatabaseConnection connection =
                    new PostgreSQLConnection(
                            "CONN-" + connectionCounter
                    );

            connection.markInUse();
            allConnections.add(connection);

            System.out.println("Created new connection: "
                    + connection.getConnectionId());

            return connection;
        }

        System.out.println("No available connections!");
        return null;
    }

    @Override
    public boolean release(DatabaseConnection connection) {

        if (connection == null) {
            System.out.println("Invalid connection.");
            return false;
        }

        if (!allConnections.contains(connection)) {
            System.out.println("Connection does not belong to this pool.");
            return false;
        }

        if (!connection.isInUse()) {
            System.out.println("Connection is already available.");
            return false;
        }

        connection.markAvailable();
        availableConnections.offer(connection);

        System.out.println("Released connection: "
                + connection.getConnectionId());

        return true;
    }

    public void displayPoolStatus() {

        System.out.println("\n--- CONNECTION POOL STATUS ---");

        System.out.println("Database: PostgreSQL");
        System.out.println("Maximum connections: "
                + maximumConnections);

        System.out.println("Total connections: "
                + allConnections.size());

        System.out.println("Available connections: "
                + availableConnections.size());

        System.out.println("Active connections: "
                + (allConnections.size()
                - availableConnections.size()));
    }
}

public class DatabaseConnectionPoolDemo {

    public static void main(String[] args) {

        DatabaseConnectionPool pool =
                new DatabaseConnectionPool(2);

        System.out.println("REQUESTING CONNECTIONS");

        DatabaseConnection connection1 = pool.acquire();
        DatabaseConnection connection2 = pool.acquire();

        pool.displayPoolStatus();

        System.out.println("\nREQUESTING ANOTHER CONNECTION");

        DatabaseConnection connection3 = pool.acquire();

        System.out.println("\nRELEASING CONNECTION");

        pool.release(connection1);

        System.out.println("\nREQUESTING CONNECTION AGAIN");

        connection3 = pool.acquire();

        pool.displayPoolStatus();

        System.out.println("\nRELEASING REMAINING CONNECTIONS");

        pool.release(connection2);
        pool.release(connection3);

        pool.displayPoolStatus();
    }
}
