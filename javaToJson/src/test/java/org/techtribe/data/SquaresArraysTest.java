package org.techtribe.data;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SquaresArraysTest {

    @Test
    void testIfArraysIsSquared(){
        int []numbers = {1,2,3,4,5};
        SquaresArrays  number = new SquaresArrays();
        int[]actual = number.squareArrays(numbers);
        int[] expected = {1,4,9,16,25};
        assertArrayEquals(expected,actual);


    }

}