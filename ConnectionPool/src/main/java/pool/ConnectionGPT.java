package pool;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

// ❌ Removed deprecated import:
// import org.postgresql.jdbc2.optional.ConnectionPool;

public class ConnectionGPT {

    private static final String URL =
        "jdbc:postgresql://localhost:5432/commerce?user=postgres&password=Vishnu@2525";

    private static final String DRIVER = "org.postgresql.Driver";
    private static final int POOL_SIZE = 4;

    private static final List<Connection> connectionPool = new ArrayList<>();
    private static final List<Connection> usedConnections = new ArrayList<>();

    // Load driver + initialize pool
    static {
        try {
            Class.forName(DRIVER);
            for (int i = 0; i < POOL_SIZE; i++) {
                connectionPool.add(createConnection());
            }
            System.out.println("Connection Pool Initialized with " + POOL_SIZE + " connections.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Create new DB connection
    private static Connection createConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Borrow a connection from pool
    public static synchronized Connection getConnection() throws SQLException {
        if (connectionPool.isEmpty()) {
            System.out.println("No free connections. Creating a new one...");
            connectionPool.add(createConnection());
        }
        Connection con = connectionPool.remove(connectionPool.size() - 1);
        usedConnections.add(con);
        return con;
    }

    // Return connection to pool
    public static synchronized void releaseConnection(Connection con) {
        usedConnections.remove(con);
        connectionPool.add(con);
        System.out.println("Connection returned to pool.");
    }

    // Shutdown pool
    public static synchronized void shutdown() throws SQLException {
        for (Connection con : connectionPool) {
            con.close();
        }
        for (Connection con : usedConnections) {
            con.close();
        }
        connectionPool.clear();
        usedConnections.clear();
        System.out.println("Connection Pool Shut Down.");
    }

    // Main test
    public static void main(String[] args) throws Exception {

        Connection con1 = ConnectionGPT.getConnection();
        System.out.println("Got connection: " + con1);

        Connection con2 = ConnectionGPT.getConnection();
        System.out.println("Got connection: " + con2);

        ConnectionGPT.releaseConnection(con1);
        ConnectionGPT.releaseConnection(con2);

        ConnectionGPT.shutdown();
    }
}
