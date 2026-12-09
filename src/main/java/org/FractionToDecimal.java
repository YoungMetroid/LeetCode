package org;

import java.util.HashSet;

public class FractionToDecimal {


    public String fractionToDecimal(int numerator, int denominator){
        double d = (double)numerator/denominator;

        int num = (int)d;

        d = d-num;
        String s = String.valueOf(d);


        HashSet<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        int repeatedValue =0;
        for(int i = 2; i <  s.length(); i++){
            if(set.contains(s.charAt(i))){
                repeatedValue = i;
                break;
            }
            else{
                set.add(s.charAt(i));
                sb.append(s.charAt(i));
            }
        }

        if((sb.toString().length()*2)+2 < s.length()){
            //System.out.println(s.substring(repeatedValue,repeatedValue+sb.toString().length()));
            for(int i =0; i < sb.toString().length(); i++) {
                String sub = s.substring(repeatedValue,repeatedValue + sb.toString().length()-i);
                if (sub.equals(sb.toString().substring(i))) {
                    return num
                            + ".("
                            + s.substring(repeatedValue, repeatedValue + sb.toString().length())
                            + ")";
                }
            }
        }

        double value = (double)numerator/denominator;
        if(value - (int) value == 0){
            return String.valueOf(numerator/denominator);
        }
        else{
            return String.valueOf((double)numerator/denominator);
        }
    }
}
