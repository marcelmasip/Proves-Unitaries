package Merger;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MergerEmptyListsTest {
    List<Integer> list1;
    List<Integer> list2;
    Merger m;

    @BeforeEach
    public void setup(){
        list1 = new ArrayList<>();
        list2 = new ArrayList<>();
        m = new Merger();
    }

    @Test
    void testReturnsEmpty(){
        List<Integer> list = m.mergeSorted(list1, list2);
        assertEquals(new ArrayList<>(), list);
    }

    @Test
    void testNotThrowException(){
        assertDoesNotThrow(() -> m.mergeSorted(list1, list2));
    }
}
