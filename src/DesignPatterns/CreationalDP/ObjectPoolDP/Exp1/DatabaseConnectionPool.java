package DesignPatterns.CreationalDP.ObjectPoolDP.Exp1;

import java.util.LinkedList;
import java.util.Queue;

public class DatabaseConnectionPool {

    private final Queue<DatabaseConnection> availableconnections = new LinkedList<>();
    private final int MAX_POOL_SIZE ;

    public DatabaseConnectionPool(int poolSize){
        this.MAX_POOL_SIZE = poolSize;
        for(int i=0;i<poolSize;i++){
            availableconnections.add(new DatabaseConnection());
        }
    }

    public synchronized DatabaseConnection borrowConnection(){
        if(availableconnections.isEmpty()){
            System.out.println("No available connection. Please wait...");
            return null;
        }

        DatabaseConnection connection = availableconnections.poll();
        System.out.println("Borrowing connection...");
        return connection;
    }

    public synchronized void returnConnection(DatabaseConnection connection){
            if (connection!=null){
                availableconnections.offer(connection);
                System.out.println("Returning connection to pool.");
            }
    }

    public synchronized int availableCount() {
        return availableconnections.size();
    }

}
