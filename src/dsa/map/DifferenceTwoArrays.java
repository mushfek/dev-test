package dsa.map;

import java.util.*;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class DifferenceTwoArrays {

    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>(Arrays.stream(nums1).boxed().toList());
        Set<Integer> set2 = new HashSet<>(Arrays.stream(nums2).boxed().toList());

        Set<Integer> commons = new HashSet<>();
        for (Integer i : set1) {
            if (set2.contains(i)) {
                commons.add(i);
            }
        }

        set1.removeAll(commons);
        set2.removeAll(commons);

        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>(set1));
        result.add(new ArrayList<>(set2));

        return result;
    }
}
