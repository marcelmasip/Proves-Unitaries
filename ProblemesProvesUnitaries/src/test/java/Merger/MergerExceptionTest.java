package Merger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergerExceptionTest {

    Merger m;
    List<Integer> list1;
    List<Integer> list2;

    @BeforeEach
    public void setup(){
        m = new Merger();
        list1 = new ArrayList<>();
        list2 = new ArrayList<>();
    }

    @Test
    void testRepeatNumber(){
        list1 = Arrays.asList(1,1,1);
        list2 = Arrays.asList(1,2,3);
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list1,list2));
    }

    @Test
    void testUnorganizedList(){
        list1 = Arrays.asList(1,3,2);
        list2 = Arrays.asList(15,8);
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list1,list2));
    }
}
