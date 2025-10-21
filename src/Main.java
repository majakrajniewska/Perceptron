public class Main {
    public static void main(String[] args) {
        Perceptron p = new Perceptron(4);
        Trainer t = new Trainer(.2f, 0.3f, 4, "iris");
        System.out.println("---------------TRAINING STAGE--------------\n");
        t.train(p);
        System.out.println("---------------TESTING STAGE--------------\n");
        t.test(p);
    }
}