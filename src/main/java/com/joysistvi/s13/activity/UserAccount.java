package com.joysistvi.s13.activity; // package

public class UserAccount { // class

    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String email;
    private String password;

    public UserAccount() {}

    // Constructor
    public UserAccount(String firstName, String middleName, String lastName, String address, String email, String password) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.address = address;
        setEmail(email);
        setPassword(password);
    }

    // Start: GETTER ============================================================
    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {


        return email;
    }

    public String getPassword() {
        return password;
    }
    // End: GETTER ===========================================================

    // Start: SETTER ==========================================================
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {

        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email format.");
            this.email = null;
        }

    }

    public void setPassword(String password) {

        if (password != null && password.length() > 8) {
            this.password = password;
        } else {
            System.out.println("Password must be longer than 8 characters.");
            this.password = null;
        }
    }
    // End: SETTER ==========================================================

    @Override
    public String toString() {
        return "=== Account Details ===\n"
                + "Full Name: " + firstName + " " + middleName + " " + lastName + "\n"
                + "Email: " + email + "\n"
                + "Address: " + address + "\n";

    }

} // class
