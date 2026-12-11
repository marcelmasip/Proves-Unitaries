package Dictionary;

import org.AlreadyDefinedException;
import org.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class DictionaryOneWordTest {
    private DictionaryImpl dic;

    @BeforeEach
    public void Setup(){
        dic = new DictionaryImpl();
        dic.DefineWord("paraula","Allò que és dit.");
    }

    @Test
    void testWordExists() throws NotDefinedException {
        assertEquals("Allò que és dit.", dic.getDefinitions("paraula").get(0));
        assertEquals(1, dic.getDefinitions("paraula").size());
    }

    @Test
    void testWordIsRight() throws NotDefinedException{
        assertNotEquals("paraula", dic.getDefinitions("paraula").get(0));
    }

    @Test
    void testNoWrongWords(){
        assertThrows(NotDefinedException.class, () -> dic.getDefinitions("algo"));
    }

    @Test
    void testAddSecondDefiniton() throws NotDefinedException{
        dic.DefineWord("paraula", "Prometença verbal.");
        assertEquals("Prometença verbal.", dic.getDefinitions("paraula").get(1));
        assertEquals(Arrays.asList("Allò que és dit.","Prometença verbal."), dic.getDefinitions("paraula"));
        assertNotEquals("Prometença verbal.", dic.getDefinitions("paraula").get(0));
        assertNotEquals("Allò que és dit.", dic.getDefinitions("paraula").get(1));
    }

    @Test
    void testAddAlreadyExistingDefinition(){
        assertThrows(AlreadyDefinedException.class, () -> dic.DefineWord("paraula", "Allò que és dit."));
    }
}
