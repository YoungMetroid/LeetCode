package org.problems.info;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HighestGradeAverage {

    public int highestGradeAverage(List<String[]> studentGrades){

        HashMap<String,List<Integer>> map = new HashMap<>();
        for(String[] student : studentGrades){
            map.computeIfAbsent(student[0],k->new ArrayList<>()).add(Integer.valueOf(student[1]));
        }

        int average = 0;
        for(Map.Entry<String,List<Integer>> entrySet: map.entrySet()){
            List<Integer> grades = entrySet.getValue();
            int sum = 0;
            for(Integer grade:grades){
                sum+=grade;
            }
            sum = sum/grades.size();

            if(sum > average){
                average = sum;
            }
        }

        return average;
    }
}
