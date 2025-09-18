package dsa.lc;

import java.util.HashSet;
import java.util.Set;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class ContainsDuplicate217 {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> scanned = new HashSet<>();

        for (Integer n : nums) {
            if (scanned.contains(n)) {
                return true;
            } else {
                scanned.add(n);
            }
        }

        return false;
    }
}
