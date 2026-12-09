import org.FractionToDecimal;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FractionToDecimalTest {


    static FractionToDecimal fractionToDecimal;

    @BeforeAll
    static void setup(){
        fractionToDecimal = new FractionToDecimal();
    }


    @Test
    void test1(){
        String fraction = fractionToDecimal.fractionToDecimal(4,333);

        assertEquals("0.(012)",fraction);
    }
    @Test
    void test2(){
        String fraction = fractionToDecimal.fractionToDecimal(1,2);

        assertEquals("0.5",fraction);
    }
    @Test
    void test3(){
        String fraction = fractionToDecimal.fractionToDecimal(2,1);

        assertEquals("2",fraction);
    }


}
