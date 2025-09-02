package org.transunion;

import java.util.Objects;

public class EmployeeWithHashCodeEquals implements Comparable<EmployeeWithHashCodeEquals> {
    private final int id;
    private final String firstName;
    private final String lastName;

    public EmployeeWithHashCodeEquals(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    @Override
    public String toString() {
        return "EmployeeWithHashCodeEquals{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeWithHashCodeEquals that = (EmployeeWithHashCodeEquals) o;
        return id == that.id && firstName.equals(that.firstName) && lastName.equals(that.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName);
    }

    @Override
    public int compareTo(EmployeeWithHashCodeEquals o) {
        return Integer.compare(this.id, o.id);
    }
}
