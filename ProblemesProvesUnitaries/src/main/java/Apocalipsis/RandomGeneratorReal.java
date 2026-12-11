package Apocalipsis;

import java.util.Random;

public class RandomGeneratorReal implements RandomGenerator {
    private Random random = new Random();

    @Override
    public double generateInfect() {
        return random.nextDouble();
    }
}
