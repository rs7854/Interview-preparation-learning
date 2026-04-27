package DesignPatterns.CreationalDP.ObjectPoolDP.Exp1;

public class MainDemo {

    public static void main(String[] args) {
        DatabaseConnectionPool pool = new DatabaseConnectionPool(2);

        // Borrow two connections
        DatabaseConnection conn1 = pool.borrowConnection();
        conn1.connect();

        System.out.println("1st Available connections in pool: " + pool.availableCount());


        DatabaseConnection conn2 = pool.borrowConnection();
        conn2.connect();

        System.out.println("2nd Available connections in pool: " + pool.availableCount());


        // Trying to borrow third (none available)
        DatabaseConnection conn3 = pool.borrowConnection(); // Should print waiting message

        System.out.println("3rdAvailable connections in pool: " + pool.availableCount());


        // Return one connection
        conn1.disconnect();
        pool.returnConnection(conn1);

        System.out.println("4th Available connections in pool: " + pool.availableCount());


        // Now borrow again
        conn3 = pool.borrowConnection();
        conn3.connect();

        System.out.println("5th Available connections in pool: " + pool.availableCount());


        // Clean up
        conn2.disconnect();
        pool.returnConnection(conn2);

        System.out.println("6th Available connections in pool: " + pool.availableCount());


        conn3.disconnect();
        pool.returnConnection(conn3);

        System.out.println("7th Available connections in pool: " + pool.availableCount());
    }
}



