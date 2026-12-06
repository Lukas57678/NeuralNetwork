import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {

    private int NeuronsID = 1;
    private int NeuralNetworkID;

    private double[] hiddenLayerOutputs = new double[4];
    private double[] outputLayerOutputs = new double[2];

    private List<Neuron> hiddenLayer = new ArrayList<>();
    private List<Neuron> outputLayer = new ArrayList<>();


    public NeuralNetwork(int NeuralNetworkID) {
        this.NeuralNetworkID = NeuralNetworkID;
        createDirectory();
        createHiddenNeurons();
        createOutputNeurons();
    }

    public double[] calculateWithInputs(double firstInput, double secondInput) {
        manageHiddenNeurons(new double[]{firstInput, secondInput});
        manageOutputNeurons();
        return outputLayerOutputs;
    }
    

    public void createDirectory() {
        Path path = Path.of("ValuesNeuralNetwork","WeightsAndBiases_" + NeuralNetworkID);
        try {
            Files.createDirectories(path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void manageHiddenNeurons(double[] inputs) {
        for(int i = 0; i < hiddenLayer.size(); i++) {
            hiddenLayerOutputs[i] = hiddenLayer.get(i).calculateOutput(inputs);
        }
    }

    public void createHiddenNeurons() {
        hiddenLayer = createNeuronlayer(2, 4, new int[]{0, 0, 0, 0});
    }

    public  void manageOutputNeurons() {
        for(int i = 0; i < outputLayer.size(); i++) {
            outputLayerOutputs[i] = outputLayer.get(i).calculateOutput(hiddenLayerOutputs);
        }
    }

    public void createOutputNeurons() {
        outputLayer = createNeuronlayer(4, 2, new int[]{1, 2});
    }

    public  List<Neuron> createNeuronlayer(int inputsNumber, int NeuronsNumber, int[] activationFunction) {

        List<Neuron> list = new ArrayList<>();

        for(int i = 0; i < NeuronsNumber; i++) {
            list.add(new Neuron(inputsNumber, activationFunction[i], NeuronsID, NeuralNetworkID));
            NeuronsID++;
        }
        return list;
    }
}