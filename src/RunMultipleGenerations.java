import java.util.ArrayList;
import java.util.List;

public class RunMultipleGenerations {
    static double bestResult = Double.MAX_VALUE;

    public static void gens(int generations, int NumberOfNeuralNetworks, double[][] inputs, double[][] expectedResults) {
        for (int i = 0; i < generations; i++) {
            bestResult = oneGeneration(NumberOfNeuralNetworks,inputs, expectedResults);
        }
    }
    public static double oneGeneration(int NumberOfNeuralNetworks, double[][] inputs, double[][] expectedResults) {
        List<NeuralNetwork> neuralNetworks = new ArrayList<>();

        for (int NeuralNetworkID = 0; NeuralNetworkID < NumberOfNeuralNetworks; NeuralNetworkID++) {
            neuralNetworks.add(new NeuralNetwork(NeuralNetworkID));
        }

        double[][][] Results = new double[NumberOfNeuralNetworks][inputs.length][inputs[0].length]; // Assuming each neural network has one output

        for (int i = 0; i < NumberOfNeuralNetworks; i++) {
            for (int j = 0; j < inputs.length; j++) {
                Results[i][j] = neuralNetworks.get(i).calculateWithInputs(inputs[j][0], inputs[j][1]);
            }
        }
        
        double[] scores = GiveScore.giveScore(NumberOfNeuralNetworks, expectedResults, Results);
        return SaveBest.saveBestNeuralNetwork(scores, bestResult);
    }
}
