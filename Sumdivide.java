  
import java.util.*;

public class Sumdivide {
    public static void main(String[] args) {

        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        // Remainder 0 exists at index -1
        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int rem = sum % k;

            // Handle negative remainder
            if (rem < 0) {
                rem += k;
            }

            if (map.containsKey(rem)) {

                int len = i - map.get(rem);
                maxLen = Math.max(maxLen, len);

            } else {

                // Store only the first occurrence
                map.put(rem, i);
            }
        }

        System.out.println("Longest length: " + maxLen);
    }
}


