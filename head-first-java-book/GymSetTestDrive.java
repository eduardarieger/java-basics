// classe para criar objetos:
class GymSet {
    int reps, weight;

    void lightWeight() {
        System.out.println("Light weight baby!");
    }
}

public class GymSetTestDrive {
    public static void main(String[] args) {
        GymSet set1 = new GymSet(); // criando o objeto set1 da classe GymSet!
        // acessando suas variáveis e métodos:
        set1.reps = 8;
        set1.weight = 350;
        set1.lightWeight();
    }
}
