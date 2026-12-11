package Task_Scheduling;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Composed implements Task{

    List<Task> SUBTASQUES = new ArrayList<>();

    public void addSubTask(Task subtask){
        SUBTASQUES.add(subtask);
    }

    @Override
    public BigDecimal costInEuros() {
        BigDecimal cost = new BigDecimal("0.0");
        for(int i=0; i<SUBTASQUES.size(); i++){
            BigDecimal taskCost = SUBTASQUES.get(i).costInEuros();
            cost = cost.add(taskCost);
        }
        return cost;
    }
}
