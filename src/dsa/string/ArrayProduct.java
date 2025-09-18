package dsa.string;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class ArrayProduct {

    public static int[] productExceptSelf(int[] nums) {
        int zeroCounter = 0;
        int mul = 1;
        for (int num : nums) {
            if (num == 0) {
                zeroCounter++;
            } else {
                mul *= num;
            }
        }

        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (zeroCounter == 0) {
                result[i] = mul / nums[i];
            } else {
                if (zeroCounter == 1) {
                    if (nums[i] == 0) {
                        result[i] = mul;
                    }
                } else {
                    result[i] = 0;
                }
            }
        }

        return result;
    }
}
