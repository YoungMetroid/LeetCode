package problems;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.problems.SearchInsertPosition;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchInsertPositionTest {


    public static SearchInsertPosition sip;

    @BeforeAll
    static void initAll(){
        sip = new SearchInsertPosition();
    }

    @Test
    void searchFor_1(){
        int i = sip.searchInsert(new int[]{1,2,3,4,5,6,7,8,9,10}, 1);

        assertEquals(0,i);
    }
    @Test
    void searchFor_2(){

        int i = sip.searchInsert(new int[]{1,2,3,4,5,6,7,8,9,10}, 2);

        assertEquals(1,i);
    }
    @Test
    void searchFor_10(){
        int i = sip.searchInsert(new int[]{1,2,3,4,5,6,7,8,9,10}, 10);

        assertEquals(9,i);
    }
    @Test
    void searchFor_9(){
        int i = sip.searchInsert(new int[]{1,2,3,4,5,6,7,8,9,10}, 9);

        assertEquals(8,i);
    }

    @Test
    void searchForMissingTarget_4(){
        int i = sip.searchInsert(new int[]{1,2,3,5,6,7,8,9,10}, 4);

        assertEquals(3,i);
    }

    @Test
    void searchForMissingTarget_40(){
        int i = sip.searchInsert(new int[]{11,12,23,50,51,52,53,60,70,80,90,100}, 40);

        assertEquals(3,i);
    }
    @Test
    void searchForMissingTarget_10(){
        int i = sip.searchInsert(new int[]{11,12,23,50,51,52,53,60,70,80,90,100}, 10);

        assertEquals(0,i);
    }
}
