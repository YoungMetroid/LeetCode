package info;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.problems.info.HighestGradeAverage;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HighestGradeAverageTest {

     static HighestGradeAverage hga;
     static List<String[]> studentGrades1;

    @BeforeAll
    static void setup(){
        hga = new HighestGradeAverage();
        studentGrades1 = List.of(
                new String[]{"Bob","87"},
                new String[]{"Mike","35"},
                new String[]{"Bob", "52"},
                new String[]{"Jason", "35"},
                new String[]{"Mike", "55"},
                new String[]{"Jessica", "99"}
        );
    }

    @Test
    void test1(){

        int highestAvg = hga.highestGradeAverage(studentGrades1);

        assertEquals(99,highestAvg);
    }
}
