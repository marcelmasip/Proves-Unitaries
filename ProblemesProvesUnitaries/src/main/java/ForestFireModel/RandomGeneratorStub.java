package ForestFireModel;

public class RandomGeneratorStub implements RandomGenerator{
    public double PBurn = 0.2;
    public double PGrowth = 0.001;

    @Override
    public double generateBurn() {
        return PBurn;
    }

    @Override
    public double generateGrowth() {
        return PGrowth;
    }
}
