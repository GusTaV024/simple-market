package users;

/*
Manager's password works for both admin and market access.
*/

public class Manager extends Person {

    int password;

    public void setPassword(int password) {
        this.password = password;
    }

    public int getPassword() {
        return this.password;
    }
}
