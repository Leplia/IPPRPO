import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Randoming {
    public static void main(String[] args) {
        List<Integer> array = new ArrayList<Integer>();
        Random random = new Random();
            for (int i = 0; i < 5; i++) {
                array.add(random.nextInt(100) + 1);
            }
            array.sort(Integer::compareTo);
            for (int i = 0; i < 5; i++) {
                System.out.print(array.get(i) + " ");
            }
    }
}
