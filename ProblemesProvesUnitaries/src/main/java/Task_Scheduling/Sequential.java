package Task_Scheduling;

public class Sequential extends Composed implements Task{

    @Override
    public int durationInDays() {
        int total = 0;

        for(int i=0; i<SUBTASQUES.size(); i++){
            total += SUBTASQUES.get(i).durationInDays();
        }
        return total;
    }
}
