package Merger;

import java.util.ArrayList;
import java.util.List;

public class Merger {
    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2) throws IllegalArgumentException{

        checker(list1);
        checker(list2);

        List<Integer> newList = new ArrayList<>();
        int i=0, j=0;

        while (i < list1.size() && j < list2.size()){

            if(list2.get(j) < list1.get(i)){
                newList.add(list2.get(j));
                j++;

            } else if(list2.get(j) > list1.get(i)){
                newList.add(list1.get(i));
                i++;

            } else {
                newList.add(list1.get(i));
                i++; j++;
            }
        }
        while (i < list1.size()) newList.add(list1.get(i++));
        while (j < list2.size()) newList.add(list2.get(j++));

        return newList;
    }

    private void checker(List<Integer> list){
        for(int i=1; i< list.size(); i++){
            if(list.get(i-1) >= list.get(i))    {
                throw new IllegalArgumentException("Nombre repetit o llista desordenada");
            }
        }
    }
}
