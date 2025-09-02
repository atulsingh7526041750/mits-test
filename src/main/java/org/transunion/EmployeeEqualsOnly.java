
package org.transunion;

import java.util.Objects;

/**
 * Only equals is overridden (violates the equals/hashCode contract).
 */
public class EmployeeEqualsOnly {
    private final int id;
    private final String firstName;
    private final String lastName;

    public EmployeeEqualsOnly(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeEqualsOnly that = (EmployeeEqualsOnly) o;
        return id == that.id && firstName.equals(that.firstName) && lastName.equals(that.lastName);
    }



}
