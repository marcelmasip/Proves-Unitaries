package Merger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergerOneEmptyClassTest {

    Merger m;
    List<Integer> list1;
    List<Integer> list2;
    List<Integer> listEmpty;

    @BeforeEach
    public void setup(){
        m = new Merger();
        list1 = Arrays.asList(1,4);
        list2 = Arrays.asList(2,7);
        listEmpty = new ArrayList<>();
    }

    @Test
    void testFirstListEmpty(){
        List<Integer> completeList = m.mergeSorted(listEmpty, list1);
        assertEquals(Arrays.asList(1,4), completeList);
        assertTrue(completeList.size() == 2);
    }

    @Test
    void testSecondListEmpty(){
        List<Integer> completeList = m.mergeSorted(list2, listEmpty);
        assertEquals(Arrays.asList(2,7), completeList);
        assertTrue(completeList.size() == 2);
    }
}
