import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    // My solution
    // Time complexity: O(n^2)
    // Space complexity: O(1)
    public boolean hasDuplicate(int[] nums) {
        List<Integer> numsTraversed = new ArrayList<>();
        for (int num : nums) {
            if (numsTraversed.contains(num)) {
                return true;
            }
            numsTraversed.add(num);
        }
        return false;
    }

    // Sorting solution
    // Time complexity: O(nlogn)
    // Space complexity: O(n) 
    public boolean hasDuplicateSorting(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        return false;
    }

    // Hash Set solution
    // Time complexity: O(n)
    // Space complexity: O(n)
    public boolean hasDuplicateSol(int[] nums) {
        Set<Integer> numsTraversed = new HashSet<>();
        for (int num : nums) {
            if (numsTraversed.contains(num)) {
                return true;
            }
            numsTraversed.add(num);
        }
        return false;
    }

    // Hash Set solution
    // Time complexity: O(n)
    // Space complexity: O(n)
    public boolean hasDuplicateHashSetLength(int[] nums) {
        return Arrays.stream(nums).distinct().count() < nums.length;
    }
}
