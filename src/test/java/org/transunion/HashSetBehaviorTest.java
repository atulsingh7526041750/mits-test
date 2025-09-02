package org.transunion;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

public class HashSetBehaviorTest {
    @Test
    void withoutEqualsOrHashCode(){
    EmployeePojo employeePojo1 = new EmployeePojo(1, "Atul", "Singh");
    EmployeePojo employeePojo2 = new EmployeePojo(1, "Atul", "Singh");
    HashSet<EmployeePojo>employeePojoHashSet =new HashSet<>();
    employeePojoHashSet.add(employeePojo1);
    employeePojoHashSet.add(employeePojo2);
    assertEquals(2,employeePojoHashSet.size(),"Hash Set size should be 2 only");


}

    @Test
    void onlyHashCodeImplemented() {
        EmployeeHashOnly e1 = new EmployeeHashOnly(1, "Atul", "Singh");
        EmployeeHashOnly e2 = new EmployeeHashOnly(1, "Atul", "Singh");
        HashSet<EmployeeHashOnly> set = new HashSet<>();
        set.add(e1);
        set.add(e2);
        assertEquals(2, set.size(), "Still duplicates; equals not implemented.");
    }


    @Test
    void onlyEqualsImplemented() {
        EmployeeEqualsOnly e1 = new EmployeeEqualsOnly(1, "Atul", "Singh");
        EmployeeEqualsOnly e2 = new EmployeeEqualsOnly(1, "Atul", "Singh");
        HashSet<EmployeeEqualsOnly> set = new HashSet<>();
        set.add(e1);
        set.add(e2);
        assertEquals(2, set.size(), "Still duplicates; hash codes differ so HashSet won't call equals.");
    }



    @Test
    void equalsAndHashCodeImplemented() {
        EmployeeWithHashCodeEquals e1 = new EmployeeWithHashCodeEquals(1, "Atul", "Singh");
        EmployeeWithHashCodeEquals e2 = new EmployeeWithHashCodeEquals(1, "Atul", "Singh");
        HashSet<EmployeeWithHashCodeEquals> set = new HashSet<>();
        set.add(e1);
        set.add(e2);
        assertEquals(1, set.size(), "Duplicates removed when equals & hashCode align.");
    }





}
