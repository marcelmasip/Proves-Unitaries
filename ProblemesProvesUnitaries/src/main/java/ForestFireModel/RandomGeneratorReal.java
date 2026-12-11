package ForestFireModel;
import java.util.Random;
import java.util.random.*;

public class RandomGeneratorReal implements RandomGenerator{
    private Random random = new Random();

    @Override
    public double generateGrowth() {
        return random.nextDouble();
    }

    @Override
    public double generateBurn() {
        return random.nextDouble();
    }
}
