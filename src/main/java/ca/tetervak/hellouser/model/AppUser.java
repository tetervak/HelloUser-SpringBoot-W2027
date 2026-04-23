package ca.tetervak.hellouser.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@SuppressWarnings({"LombokGetterMayBeUsed","LombokSetterMayBeUsed"})
public class AppUser {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String userFirstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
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
        return "AppUser [userFirstName=" + userFirstName + ", userLastName=" + userLastName + "]";
    }
}
