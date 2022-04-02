package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Stack;

public class ConnectionPool {

    //private Set<Connection> connections;
    private static ConnectionPool instance = null;
    private Stack<Connection> connections = new Stack<>();
    private static final int SIZE = 10;

    public void openAllConnections() throws SQLException {
        for (int i = 0; i < SIZE; i++) {
            connections.push(DriverManager.getConnection(JDBCUtils.URL, JDBCUtils.USER, JDBCUtils.PASSWORD));
        }
    }

    private ConnectionPool() throws SQLException {
        openAllConnections();
    }

    public static ConnectionPool getInstance() throws SQLException {
        if (instance == null) {
            synchronized (ConnectionPool.class) {
                if (instance == null) {
                    instance = new ConnectionPool();
                }
            }
        }
        return instance;
    }

    Connection getConnection() throws InterruptedException {

        if (connections.empty()) {
            synchronized (connections) {
                connections.wait();
            }
        }
        return connections.pop();
    }

    //todo check it
    void restoreConnection(Connection connection) throws SQLException {
        if (connections.size()< SIZE  && !connection.isClosed()){
            connections.add(connection);
        }
    }

    void closeAllConnection() throws SQLException {
        if (connections.size() == SIZE) {
            for (Connection conn : connections) {
                conn.close();
            }
        }
    }

    public void returnConnection(Connection conn) {

        synchronized (connections) {
            connections.push(conn);
            connections.notify();
        }

    }


}
