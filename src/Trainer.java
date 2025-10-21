import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Trainer {
    float eta; //zmienna ucząca
    float beta; //zmienna uczenia progu
    int dimension;
    String directory;
    Map<float[], Integer> trainMap;
    Map<float[], Integer> testMap;

    public Trainer(float eta, float beta, int dimension, String directory) {
        this.eta = eta;
        this.beta = beta;
        this.dimension = dimension;
        this.directory = directory;
        trainMap = new HashMap<>();
        testMap = new HashMap<>();

        //get data from txt files to map
        uploadData("data/" + directory + "/train_data.txt", trainMap);
        uploadData("data/"+ directory + "/test_data.txt", testMap);
    }

    public void train(Perceptron perceptron) {
        for(Map.Entry<float[], Integer> entry : trainMap.entrySet()){
            perceptron.learn(perceptron.compute(entry.getKey()), entry.getValue(), entry.getKey(), eta, beta);
        }
    }
    public void test(Perceptron perceptron) {
        for(Map.Entry<float[], Integer> entry : testMap.entrySet()){
            if(perceptron.compute(entry.getKey()) == entry.getValue()){
                System.out.println("CORRECT :))");
            } else {
                System.out.println("WRONG :((");
            }
        }
    }
    private void uploadData(String path, Map<float[], Integer> data){
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue; // skip empty lines

                String[] parts = line.split(",");
                if (parts.length != dimension+1) continue; // skip malformed lines

                // Parse the 4 numeric features
                float[] features = new float[dimension];
                for (int i = 0; i < dimension; i++) {
                    features[i] = Float.parseFloat(parts[i]);
                }

                // Determine class label (1 if Iris-setosa, 0 otherwise)
                String label = parts[dimension].trim();
                int value = label.equalsIgnoreCase("Iris-setosa") ? 1 : 0;

                data.put(features, value);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
