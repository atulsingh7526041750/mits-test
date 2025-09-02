
package org.transunion;

import java.util.Objects;

/**
 * Only hashCode is overridden (violates the equals/hashCode contract).
 */
public class EmployeeHashOnly {
    private final int id;
    private final String firstName;
    private final String lastName;

    public EmployeeHashOnly(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }


    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName);
    }
}
