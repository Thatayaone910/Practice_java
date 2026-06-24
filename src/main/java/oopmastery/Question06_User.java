package oopmastery;

public class Question06_User {

    private String username;
    private String password;

    public Question06_User(
            String username,
            String password
    ) {
        // TODO:
        // Store username and password
        this.password = password;
        this.username = username;
    }

    public boolean login(
            String password
    ) {
        // TODO:
        // Return true only if
        // the supplied password matches
        if (this.password.equals(password)) {
            return true;
        }
        return false;
    }

    public boolean changePassword(
            String oldPassword,
            String newPassword
    ) {
        // TODO:
        // Only change the password if:
        // 1. oldPassword matches
        // 2. newPassword is not null
        // 3. newPassword is not empty
        if(oldPassword.equals(this.password) && newPassword != null && !newPassword.isEmpty()) {
            this.password = newPassword;
            return true;
        }

        //
        // Return true if changed
        // Return false otherwise

        return false;
    }

    public String getUsername() {
        // TODO:
        return username;
    }
}