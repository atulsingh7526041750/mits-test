package org.transunion;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class StreamTest {


    @Test
    void squareAllNumbers(){
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> collect = input.stream().map(i -> i * i).collect(Collectors.toList());

        assertEquals(Arrays.asList(1,4,9,16,25),collect);


    }

    @Test
    void squareAllEvenNumber(){
        List<Integer>integerList = Arrays.asList(1,2,3,4,5,6);
        List<Object> collect = integerList.stream().filter(i -> i % 2 == 0).map(i -> i * i).collect(Collectors.toList());
        assertEquals(Arrays.asList(4,16,36),collect);
    }


}
