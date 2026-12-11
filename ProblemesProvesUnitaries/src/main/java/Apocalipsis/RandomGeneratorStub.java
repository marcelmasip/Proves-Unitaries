package Apocalipsis;

public class RandomGeneratorStub implements RandomGenerator {
    double PInf = 0.2;

    @Override
    public double generateInfect() {
        return PInf;
    }
}
