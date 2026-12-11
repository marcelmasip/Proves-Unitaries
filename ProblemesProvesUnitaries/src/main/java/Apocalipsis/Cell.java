package Apocalipsis;

import Apocalipsis.RandomGenerator;
import Apocalipsis.RandomGeneratorReal;

public class Cell {
    private static double PINFECT = 0.00006;
    private static int RECOVERP = 5;
    RandomGenerator random;
    private int recoverCounter;

    public enum State {SUSCEPTIBLE, INFECTED, RECOVERED}

    private State estat = State.SUSCEPTIBLE;

    public Cell(){
        this.random = new RandomGeneratorReal();
    }
    public Cell(RandomGenerator random, int days){
        this.random = random;
        RECOVERP = days;
    }

    public State getState(){
        return estat;
    }

    public void step(boolean hasInfectedNeighbour){
        if(estat == State.SUSCEPTIBLE){
            if(hasInfectedNeighbour || PINFECT>random.generateInfect()) {
                estat = State.INFECTED;
                recoverCounter = RECOVERP;
            }
        } else if(estat == State.INFECTED){
            if(RECOVERP == 0){
                return;
            } else {
                if (recoverCounter <= 0) {
                    estat = State.RECOVERED;
                } else {
                    recoverCounter--;
                }
            }
        }
    }
}
