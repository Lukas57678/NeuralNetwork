public class GiveScore {

    private static double[] firstMSE;
    private static double[] secondMSE;

    private static double[] Totalresult;

    public static double[] giveScore(int TotalNeuralNetworks, double[][] expectedResults, double[][][] Results) {

        firstMSE = new double[TotalNeuralNetworks];
        secondMSE = new double[TotalNeuralNetworks];
        Totalresult = new double[TotalNeuralNetworks];

        for (int i = 0; i < TotalNeuralNetworks; i++) {
            
            firstMSE[i] = calculateMSE(expectedResults[0], Results[i][0]);
            secondMSE[i] = calculateMSE(expectedResults[1], Results[i][1]);

            Totalresult[i] = firstMSE[i] + secondMSE[i];            
        }
        return Totalresult;
    }

    public static double calculateMSE(double[] expected,double[] predicted) {
        // Mean Squared Error (MSE) = (1/n) * Σ(actual - predicted)^2
        double totalError = 0;

        for (int i = 0; i < expected.length; i++) {
            double error = expected[i] - predicted[i];
            totalError += error * error;
        }

        return totalError / expected.length;
    }
}
