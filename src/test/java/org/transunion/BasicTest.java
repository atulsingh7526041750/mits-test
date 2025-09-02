package org.transunion;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BasicTest {

    @Test
    void basicAssertTest(){
        assertEquals(4,2+2,"2+2 should be 4");
        assertTrue("Hello".startsWith("H"));
    }

}
