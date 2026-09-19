package info;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.problems.info.RemoveDuplicateNumbersInArray;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;


public class RemoveDuplicateNumbersInArrayTest {

    static RemoveDuplicateNumbersInArray rdnia;

    @BeforeAll
    static void setup(){
        rdnia =  new RemoveDuplicateNumbersInArray();
    }

    @Test
    void test1(){
        int []array = new int[] {1,1,1,2,2,3,4,4,5,5};

        rdnia.removeDuplicates(array);

        assertArrayEquals(new int[]{1,2,3,4,5,0,0,0,0,0}, array);
    }

    @Test
    void test2(){
        int []array = new int[] {1,1,1};

        rdnia.removeDuplicates(array);

        assertArrayEquals(new int[]{1,0,0}, array);
    }

    @Test
    void test3(){
        int []array = new int[] {1};

        rdnia.removeDuplicates(array);

        assertArrayEquals(new int[]{1}, array);
    }

    @Test
    void test4(){
        int []array = new int[] {1,2,3,4,5,1,1,1,2,2,2,3,3,4,5,6,6,7,8,1};

        rdnia.removeDuplicates(array);

        assertArrayEquals(new int[]{1,2,3,4,5,6,7,8,0,0,0,0,0,0,0,0,0,0,0,0}, array);
    }
}
