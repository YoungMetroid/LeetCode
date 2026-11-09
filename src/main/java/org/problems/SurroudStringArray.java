package org.problems;

import java.util.Arrays;

public class SurroudStringArray {

    public static void main(String ...args){

        SurroudStringArray ssa = new SurroudStringArray();
        String[] stringArray = ssa.addBorder(5,4, "12345678901");
        Arrays.stream(stringArray).forEach(System.out::println);
    }

    private String[] addBorder(int rows, int cols, String array){
        int r=1;
        int c=0;
        String[] strArray = new String[rows];
        strArray[0] = createBorder(cols+2);
        strArray[rows-1] = strArray[0];

        StringBuilder sb = new StringBuilder("*");
        for(Character character: array.toCharArray()){
            if(c >= cols) {
                sb.append("*");
                strArray[r] = sb.toString();
                sb = new StringBuilder("*");
                c=0;
                r++;
            };
            if(r == rows-1) break;

            sb.append(character);
            c++;
        }

        return strArray;
    }

    private String createBorder(int cols){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < cols; i++){
            sb.append("*");
        }
        return sb.toString();
    }
}
