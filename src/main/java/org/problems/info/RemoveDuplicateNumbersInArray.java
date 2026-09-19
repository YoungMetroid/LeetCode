package org.problems.info;

import java.util.Arrays;

public class RemoveDuplicateNumbersInArray {

    public static void main(String ...args){

    }
    public void removeDuplicates(int[] array){
        Arrays.sort(array);
        int pointer = 1;
        int previous = array[0];
        int duplicates = 0;
        for(int i = 1; i < array.length; i++){
            if(previous == array[i]){
                duplicates++;
            }
            else{
                array[pointer] = array[i];
                pointer++;
                previous = array[i];
            }
        }

        for(int i = array.length-1, j = 0; i >= 0 && j < duplicates; i--, j++){
            array[i] = 0;
        }
    }
}
