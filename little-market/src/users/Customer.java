package users;

public class Customer extends Person {

    int password;

    public void setPassword(int password) {
        this.password = password;
    }

    public int getPassword() {
        return this.password;
    }
}
