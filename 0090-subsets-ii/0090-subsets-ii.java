import java.util.*;

class Solution {

    public void findSubsets(int ind, int[] nums,
                            List<Integer> ds,
                            List<List<Integer>> ansList) {

        // Add current subset
        ansList.add(new ArrayList<>(ds));

        for (int i = ind; i < nums.length; i++) {

            // Skip duplicate elements
            if (i != ind && nums[i] == nums[i - 1]) {
                continue;
            }

            // Pick
            ds.add(nums[i]);

            // Recursive call
            findSubsets(i + 1, nums, ds, ansList);

            // Backtrack
            ds.remove(ds.size() - 1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> ansList = new ArrayList<>();

        findSubsets(0, nums, new ArrayList<>(), ansList);

        return ansList;
    }
}