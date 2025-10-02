import java.util.Random;

public class Randoming {
    public static void main(String[] args) {
        int[] array = new int[5];
        Random random = new Random();
            for (int i = 0; i < 5; i++) {
                array[i] = random.nextInt(100) + 1;
            }
            for (int i = 0; i < 5; i++) {
                System.out.print(array[i] + " ");
            }
        }

}
