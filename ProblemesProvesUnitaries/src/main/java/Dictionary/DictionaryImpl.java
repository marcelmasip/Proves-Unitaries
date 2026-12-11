package Dictionary;

import org.AlreadyDefinedException;
import org.NotDefinedException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

interface Dictionary {
    void DefineWord(String word, String definition);
    List<String> getDefinitions(String word)
            throws NotDefinedException;
}


public class DictionaryImpl implements Dictionary{

    private Map<String, List<String>> DICTIONARY = new HashMap<String, List<String>>();

    public DictionaryImpl(){}

    @Override
    public void DefineWord(String word, String definition) {
        if(DICTIONARY.containsKey(word)){
            for(int i=0; i<DICTIONARY.get(word).size(); i++){
                if(DICTIONARY.get(word).get(i).equals(definition)){
                    throw new AlreadyDefinedException("Ja s'ha definit una paraula amb aquesta descripció.");
                }
            }
            List<String> definicions = DICTIONARY.get(word);
            definicions.add(definition);
        } else {
            List<String> llista = new ArrayList<>();
            llista.add(definition);
            DICTIONARY.put(word, llista);
        }
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        List<String> def = DICTIONARY.get(word);
        if(def == null){
            throw new NotDefinedException("Paraula no inclosa.");
        }
        return def;
    }
}
