package Task_Scheduling;

import java.math.BigDecimal;

public class Simple implements Task{

    BigDecimal COSTEUROS = new BigDecimal("0");
    int DURATION = 0;

    public Simple(BigDecimal euros, int days){
        if(days < 0){
            throw new IllegalArgumentException("Valor negatiu detectat");
        }
        COSTEUROS = COSTEUROS.add(euros);
        DURATION = days;
    }

    @Override
    public BigDecimal costInEuros() {
        return COSTEUROS;
    }

    @Override
    public int durationInDays() {
        return DURATION;
    }
}
