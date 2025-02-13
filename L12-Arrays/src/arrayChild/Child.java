package arrayChild;

public class Child {
    private final String name;
    private final double[] weights;// can contain weights for the first 11 years
    private int weightsCount;

    public Child(String name) {
        this.name = name;
        this.weights = new double[11];
        this.weightsCount = 0;
    }

    public String getName() {
        return this.name;
    }

    public double[] getWeights() {
        return this.weights;
    }

    public int getWeightsCount() {
        return this.weightsCount;
    }

    public double getWeightAtSpecificAge(int age){
        return weights[age-1];
    }

    public void addWeight(int weight){
        weights[weightsCount] = weight;
        weightsCount++;
    }

    public double maxYearlyWeightGain(){
        double maxYearlyWeightGain = 0;
        for(int i = 1; i < weights.length; i++){
            double weightGain = weights[i] - weights [i-1];
            if(weightGain > maxYearlyWeightGain){
                maxYearlyWeightGain = weightGain;
            }
        }
        return maxYearlyWeightGain;
    }
}
