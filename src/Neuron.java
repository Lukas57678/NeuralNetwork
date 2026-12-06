import java.nio.file.Files;
import java.nio.file.Path;

public class Neuron {

    private double[] weights;
    private double bias;
    private int activationFunction; // 0 = ReLU, 1 = Sigmoid, else = Linear
    private int neuronID;
    private int NeuralNetworkID;

    public Neuron(int inputsNumber, int activationFunction, int neuronID, int NeuralNetworkID) {
        this.weights = new double[inputsNumber];
        this.activationFunction = activationFunction;
        this.neuronID = neuronID;
        this.NeuralNetworkID = NeuralNetworkID;
        getWeightsAndBias();
        mutateWeightsAndBias();
        saveWeightsAndBias();
    }

    public void mutateWeightsAndBias() {
        for (int i = 0; i < weights.length; i++) {
            weights[i] += (Math.random() * 2 - 1) * 0.1; // Random change between -0.1 and 0.1
        }
        bias += (Math.random() * 2 - 1) * 0.1; // Random change between -0.1 and 0.1
    } 

    public void getWeightsAndBias() {
        Path path = Path.of("ValuesNeuralNetwork","WeightsAndBiases_" + NeuralNetworkID, "weights_and_bias_" + neuronID + ".txt");
        try {
            String content = Files.readString(path);
            String[] parts = content.split(",");
            for (int i = 0; i < weights.length; i++) {
                weights[i] = Double.parseDouble(parts[i]);
            }
            bias = Double.parseDouble(parts[weights.length]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveWeightsAndBias() {
        Path path = Path.of("ValuesNeuralNetwork","WeightsAndBiases_" + NeuralNetworkID, "weights_and_bias_" + neuronID + ".txt");
        try {
            StringBuilder sb = new StringBuilder();
            for (double weight : weights) {
                sb.append(weight).append(",");
            }
            sb.append(bias);

            Files.writeString(path, sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double calculateOutput(double[] input) {
        double sum = this.bias;

        for (int i = 0; i < input.length; i++) {
            sum += input[i] * this.weights[i];
        }

        if (this.activationFunction == 1) {
            // Activation function (Sigmoid)

            return 1.0 / (1.0 + Math.exp(-sum));

        } else if (this.activationFunction == 0) {
            // Activation function (ReLU)

            if (sum < 0.0) {
                return 0;
            } else {
                 return sum;
            }

        } else {
            // Activation function (Linear)
            return sum; 
        }
    }

}
