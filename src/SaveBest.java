import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;

public class SaveBest {

    public static double Bestresult = 0;

    public static double saveBestNeuralNetwork(double[] Totalresult, double oldBestresult) {
        int bestNeuralNetworkID = choseBestNeuralNetwork(Totalresult);

        Path path = Path.of("ValuesNeuralNetwork", "BestNeuralNetwork");
        Path sourcePath = Path.of("ValuesNeuralNetwork", "WeightsAndBiases_" + bestNeuralNetworkID);

        if (oldBestresult < Bestresult) {
            System.out.println("The new best result is worse than the old best result. Not overwriting the old best result.");
            return oldBestresult; // Do not overwrite if the new best result is worse than the old best result
        }

        // I dont know if this is the best way to do it, but it works. 
        // It copies the whole directory of the best neural network to a new directory called BestNeuralNetwork
        // Vibe Coded
        try {
            Files.walkFileTree(sourcePath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult preVisitDirectory(Path directory, BasicFileAttributes attributes) throws IOException {
                    Path destination = path.resolve(sourcePath.relativize(directory));
                    Files.createDirectories(destination);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attributes) throws IOException {
                    Path destination = path.resolve(sourcePath.relativize(file));
                    Files.copy(file, destination, StandardCopyOption.REPLACE_EXISTING);
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Bestresult;
    }

    private static int choseBestNeuralNetwork(double[] Totalresult) {
        int bestNeuralNetworkID = 0;
        double badScore = Double.MAX_VALUE;

        for (int i = 0; i < Totalresult.length; i++) {
            if (Totalresult[i] < badScore) {
                badScore = Totalresult[i];
                bestNeuralNetworkID = i;
            }
        }
        Bestresult = badScore;
        System.out.println("Best score: " + Bestresult);

        return bestNeuralNetworkID;
    }

}