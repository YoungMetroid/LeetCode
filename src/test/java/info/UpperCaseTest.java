package info;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.problems.info.UpperCase;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class UpperCaseTest {

    static UpperCase uc;
    @BeforeAll
    static void setup(){

        uc = new UpperCase();
    }

    @Test
    void test1(){
        assertEquals("HELLOWORLD",uc.upperCase("HelloWorlD"));
    }

    @Test
    void test2(){
        assertEquals("  HELLO_-_WORLD !",uc.upperCase("  Hello_-_WorlD !"));
    }

    @Test
    void test3(){
        assertEquals("  H123EL!@#L$%^O_-_W^&*OR*()LD !",uc.upperCase("  H123el!@#l$%^o_-_W^&*or*()lD !"));
    }


}
