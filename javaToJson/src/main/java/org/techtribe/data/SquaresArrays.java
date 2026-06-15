package org.techtribe.data;

public class SquaresArrays {


    public int[] squareArrays(int[] numbers) {
        int []newArray = new int[numbers.length];
    for(int count = 0;count < numbers.length;count++){
        newArray [count]=   numbers[count] * numbers[count];

    }
    return newArray;
     }
}
