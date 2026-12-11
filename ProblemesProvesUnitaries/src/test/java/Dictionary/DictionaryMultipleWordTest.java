package Dictionary;

import org.AlreadyDefinedException;
import org.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DictionaryMultipleWordTest {
    private DictionaryImpl dic;

    @BeforeEach
    public void Setup(){
        dic = new DictionaryImpl();
        dic.DefineWord("paraula","Allò que és dit.");
        dic.DefineWord("paraula", "Prometença verbal.");
        dic.DefineWord("frase", "Oració.");
        dic.DefineWord("lletres", "Cadascun dels signes que representen els sons d’un llenguatge.");
        dic.DefineWord("lletres", "Conjunt d’estudis que hom fa a les facultats de lletres.");
    }

    @Test
    void testWordsExist() throws NotDefinedException{
        assertEquals("Allò que és dit.", dic.getDefinitions("paraula").get(0));
        assertEquals("Prometença verbal.", dic.getDefinitions("paraula").get(1));
        assertEquals("Oració.", dic.getDefinitions("frase").get(0));
        assertEquals("Cadascun dels signes que representen els sons d’un llenguatge.", dic.getDefinitions("lletres").get(0));
        assertEquals("Conjunt d’estudis que hom fa a les facultats de lletres.", dic.getDefinitions("lletres").get(1));
        assertEquals(2, dic.getDefinitions("paraula").size());
        assertEquals(1, dic.getDefinitions("frase").size());
        assertEquals(2, dic.getDefinitions("lletres").size());
    }

    @Test
    void testRightDefinition() throws NotDefinedException{
        assertNotEquals("Allò que és dit", dic.getDefinitions("frase").get(0));
        assertNotEquals("Oració.", dic.getDefinitions("paraula").get(0));
    }

    @Test
    void testAddingWordDoesntModifyOthers() throws NotDefinedException{
        dic.DefineWord("definició", "Acció de definir.");
        assertEquals(2, dic.getDefinitions("paraula").size());
        assertEquals(1, dic.getDefinitions("frase").size());
        assertEquals(2, dic.getDefinitions("lletres").size());
    }

    @Test
    void testAddedWordDoesNotStay(){
        assertThrows(NotDefinedException.class, () -> dic.getDefinitions("definició"));
    }

    @Test
    void testAddingDescDoesntModifyOthers() throws NotDefinedException{
        dic.DefineWord("frase", "Sintagma.");
        assertEquals(2, dic.getDefinitions("paraula").size());
        assertEquals(2, dic.getDefinitions("frase").size());
        assertEquals(2, dic.getDefinitions("lletres").size());
    }

    @Test
    void testAddAlreadyExistingDefinition(){
        assertThrows(AlreadyDefinedException.class, () -> dic.DefineWord("paraula", "Allò que és dit."));
        assertThrows(AlreadyDefinedException.class, () -> dic.DefineWord("paraula", "Prometença verbal."));
        assertThrows(AlreadyDefinedException.class, () -> dic.DefineWord("frase", "Oració."));
        assertThrows(AlreadyDefinedException.class, () -> dic.DefineWord("lletres", "Cadascun dels signes que representen els sons d’un llenguatge."));
        assertThrows(AlreadyDefinedException.class, () -> dic.DefineWord("lletres", "Conjunt d’estudis que hom fa a les facultats de lletres."));
    }
}
