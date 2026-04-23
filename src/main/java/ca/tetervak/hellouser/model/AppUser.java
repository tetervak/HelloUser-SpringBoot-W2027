package ca.tetervak.hellouser.model;

@SuppressWarnings({"LombokGetterMayBeUsed","LombokSetterMayBeUsed"})
public class AppUser {

    private String userFirstName;

    private String userLastName;

    public AppUser(String firstName, String lastName) {
        this.userFirstName = firstName;
        this.userLastName = lastName;
    }

    public AppUser() {
        this("","");
    }

    public String getUserFirstName() {
        return userFirstName;
    }

    public void setUserFirstName(String userFirstName) {
        this.userFirstName = userFirstName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

    @Override
    public String toString() {
        return "AppUser{" +
                "userFirstName='" + userFirstName + '\'' +
                ", userLastName='" + userLastName + '\'' +
                '}';
    }
}
