package org.transunion;


/**
 * No equals or hashCode overridden.
 */
public class EmployeePojo {
    private final int id;
    private final String firstName;
    private final String lastName;

    public EmployeePojo(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}
