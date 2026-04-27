package DesignPatterns.CreationalDP.ObjectPoolDP.Exp1;

public class DatabaseConnection {

    private static int counter =0;
    private int id ;


    public  DatabaseConnection(){
        this.id = ++counter;
        System.out.println("Creating DatabaseConnection #" + id);
    }

    public void connect(){
        System.out.println("DatabaseConnection #" + id + " connected.");
    }

    public void disconnect(){
        System.out.println("DatabaseConnection #" + id + " disconnected.");
    }
}
