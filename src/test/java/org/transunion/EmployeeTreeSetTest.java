package org.transunion;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.TreeSet;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTreeSetTest {


    @Test
    void defaultSortingTest(){
        TreeSet<EmployeeWithHashCodeEquals> employeeWithHashCodeEquals =new TreeSet<>();
        employeeWithHashCodeEquals.add(new EmployeeWithHashCodeEquals(2, "Alok", "Pal"));
        employeeWithHashCodeEquals.add(new EmployeeWithHashCodeEquals(1, "Atul", "Singh"));
        employeeWithHashCodeEquals.add(new EmployeeWithHashCodeEquals(1,"Atul","Singh"));

        System.out.println(employeeWithHashCodeEquals);

        assertEquals(2,employeeWithHashCodeEquals.size(),"Size should be 2 only");
        assertEquals(1,employeeWithHashCodeEquals.first().getId());

    }


    @Test
    void customSortingByFirstNameOnly() {

        TreeSet<EmployeeWithHashCodeEquals> set = new TreeSet<>(Comparator.comparing(EmployeeWithHashCodeEquals::getFirstName));
        set.add(new EmployeeWithHashCodeEquals(2, "Slok", "Pal"));
        set.add(new EmployeeWithHashCodeEquals(99, "Atul", "Singh"));
        set.add(new EmployeeWithHashCodeEquals(3, "Atul", "Pal"));

        System.out.println(set);

        assertEquals(2, set.size(), "TreeSet with custom comparator de-duplicates by firstName only.");
        assertEquals("Atul", set.first().getFirstName());
    }




}
