package Task_Scheduling;

public class Parallel extends Composed implements Task{
    @Override
    public int durationInDays() {
        int max = 0;

        for(int i=0; i<SUBTASQUES.size(); i++){
            max = Math.max(max, SUBTASQUES.get(i).durationInDays());
        }
        return max;
    }
}
