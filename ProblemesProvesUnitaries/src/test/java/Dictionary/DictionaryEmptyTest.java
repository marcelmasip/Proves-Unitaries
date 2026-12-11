package Dictionary;

import org.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DictionaryEmptyTest {
    private DictionaryImpl dic;

    @BeforeEach
    public void Setup(){
        dic = new DictionaryImpl();
    }

    @Test
    void testEmpty(){
        assertThrows(NotDefinedException.class, () -> dic.getDefinitions("algo"));
        assertThrows(NotDefinedException.class, () -> dic.getDefinitions("loQueSigui"));
    }

    @Test
    void testAddWord() throws NotDefinedException{
        dic.DefineWord("paraula", "Allò que és dit.");
        List<String> def = dic.getDefinitions("paraula");
        assertEquals("Allò que és dit.", def.get(0));
        assertEquals(1, def.size());
    }
}
