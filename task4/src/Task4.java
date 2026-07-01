import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task4 {

    public static void main(String[] args) throws IOException {

        List<Integer> nums = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(Task4.class.getClassLoader().getResourceAsStream(args[0])))){
            br.lines().map(Integer::parseInt)
                    .forEach(nums::add);
        }

        Collections.sort(nums);

        int median = nums.get(nums.size() / 2);

        long moves = 0;

        for (int num : nums) {
            moves += Math.abs(num - median);
        }

        if (moves <= 20) {
            System.out.println(moves);
        } else {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        }
    }

}
