package Merger;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

public class MergerFullListsTest {
    Merger m;
    List<Integer> list1;
    List<Integer> list2;
    List<Integer> list3;
    List<Integer> list4;
    List<Integer> list5;

    @BeforeEach
    public void setup(){
        m = new Merger();
        list1 = Arrays.asList(0,6,8,13);
        list2 = Arrays.asList(2,2,5);
        list3 = Arrays.asList(2,5,6);
        list4 = Arrays.asList(3,4,5,8,13,6);
        list5 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
    }

    @Test
    void testMerger(){
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list1, list2));
        assertEquals(Arrays.asList(0,2,5,6,8,13), m.mergeSorted(list1, list3));
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list1, list4));
        assertEquals(Arrays.asList(0,1,2,3,4,5,6,7,8,9,10,13), m.mergeSorted(list1, list5));
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list2, list3));
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list2, list4));
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list2, list5));
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list4, list4));
        assertEquals(Arrays.asList(1,2,3,4,5,6,7,8,9,10), m.mergeSorted(list3, list5));
        assertThrows(IllegalArgumentException.class, () -> m.mergeSorted(list4, list5));

    }
}
