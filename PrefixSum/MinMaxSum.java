import java.util.Collections;
import java.util.List;

public class MiniMaxSum {

    public static void miniMaxSum(List<Integer> arr) {
        long sum = 0;

        for (Integer num : arr) {
            sum += num;
        }

        long minSum = sum - Collections.max(arr);
        long maxSum = sum - Collections.min(arr);

        System.out.println(minSum + " " + maxSum);
    }
}