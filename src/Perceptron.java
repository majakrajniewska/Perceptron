public class Perceptron {
    int dimension;
    float[] weights;
    float step;

    public Perceptron(int dimension) {
        this.dimension = dimension;
        weights = new float[dimension];
        step = 0.0f;
    }

    public int compute(float[] x){
        float NET = 0.0f;
        for(int i = 0; i < dimension; i++){
            NET += weights[i]*x[i];
        }
        if(NET - step >= 0) return 1;
        return 0;
    }

    //calculating new weight vector
    public void learn(int y, int d, float[] x, float eta, float beta){
        if(y == d){
            System.out.println("Correct");
            return;
        }
        System.out.println("Wrong - learning...");
        for(int i = 0; i < dimension; i++){
            weights[i] = weights[i] + (d-y) * x[i] * eta;
        }
        step = step - (d-y) * beta;
    }
}
