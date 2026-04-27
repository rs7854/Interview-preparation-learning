package JavaTopics.HashMap;

import java.util.Objects;

public class User {

    private String userName;


    public User(){

    }

    public User(String userName){
        this.userName = userName;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName);
    }

    @Override
    public String toString() {
        return "User{" +
                "userName='" + userName + '\'' +
                '}';
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

}
