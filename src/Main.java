public class Main {

    static double[][] inputs = {{30, 25},
                                {25, 45},
                                {18, 85},
                                {12, 95},
                                {8, 60}};

   
    static double[][] expectedResults = {{0.05, 32},
                                        {0.15, 27},
                                        {0.80, 15},
                                        {0.90, 10},
                                        {0.30, 9}};

    static int NumberOfNeuralNetworks = 50;
    static int generations = 100;
    public static void main(String[] args) {
        RunMultipleGenerations.gens(generations, NumberOfNeuralNetworks, inputs, expectedResults);
    }
}
