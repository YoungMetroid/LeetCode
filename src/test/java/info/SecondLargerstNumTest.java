package info;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.problems.info.SecondLargestNum;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SecondLargerstNumTest {

    static SecondLargestNum sln;
    @BeforeAll
    static void setup(){

        sln = new SecondLargestNum();
    }

    @Test
    void test1(){
        int[] array = new int[]{
                -734, 5821, 147, 9634, -412, 7288, 3056, 891, 9999, -87, 4217, 674, 8123, 256, 5409, -923
                , 733, 6198, 3842, 1075, 947, 8562, -301, 4926, 2187, 7764, 53, 6310, 349, 9821, 1654, -678
                , 7045, 2893, 512, 8367, 421, 965, 5992, 7401, -156, 3188, 6777, 204, 9234, 385, 5610, 1498
                , 8088, -45, 2716, 699, 9786, 4332, 126, 7455, -812, 5904, 3277, 864, 9102, 1863, 6534, -267
                , 4719, 755, 998, 6821, 2439, 8176, 92, 5347, 391, 7294, -589, 2753, 6432, 1187, 9506, 306
                , 8015, 4468, -771, 218, 5743, 934, 6890, 1523, 963, 7532, -128, 2864, 6157, 407, 8451, 1976
                , 524, 9328, -356, 7082, 3649, 881
        };
        int secondHighestVal = sln.findSecondLargestNum(array);
        Arrays.sort(array);

        assertTrue(secondHighestVal == array[array.length-2]);
    }

    @Test
    void test2(){
        int[] array = new int[]{1,2,3,4,5};
        int secondHighestVal = sln.findSecondLargestNum(array);
        Arrays.sort(array);

        assertTrue(secondHighestVal == array[array.length-2]);
    }

    @Test
    void test3(){
        int[] array = new int[]{5,4,3,2,1};
        int secondHighestVal = sln.findSecondLargestNum(array);
        Arrays.sort(array);

        assertTrue(secondHighestVal == array[array.length-2]);
    }

    @Test
    void test4(){
        int[] array = new int[]{0,0,0,0,0};
        int secondHighestVal = sln.findSecondLargestNum(array);
        Arrays.sort(array);

        assertTrue(secondHighestVal == array[array.length-2]);
    }
    @Test
    void test5(){
        int[] array = new int[]{0,0,0,0,1};
        int secondHighestVal = sln.findSecondLargestNum(array);
        Arrays.sort(array);

        assertTrue(secondHighestVal == array[array.length-2]);
    }
}
