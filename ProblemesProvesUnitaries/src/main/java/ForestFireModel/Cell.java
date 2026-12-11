package ForestFireModel;

public class Cell {
    private static double PBURN = 0.00006;
    private static double PGROW = 0.01;
    private RandomGenerator random;

    public enum State {EMPTY, BURNING, TREE}

    private State currentState = State.EMPTY;


    public Cell(RandomGenerator random){
        this.random = random;
    }
    public Cell(){
        this.random = new RandomGeneratorReal();
    }


    public State getState(){
        return currentState;
    }

    public void step(boolean hasBurningNeighbour){
        if(currentState == State.BURNING){
            currentState = State.EMPTY;

        } else if(currentState == State.TREE){
            if(hasBurningNeighbour || PBURN>random.generateBurn()){
                currentState = State.BURNING;
            }

        } else {
            if(PGROW > random.generateGrowth()){
                currentState = State.TREE;
            }
        }
    }
}
