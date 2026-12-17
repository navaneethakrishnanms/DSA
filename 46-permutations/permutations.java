import java.util.*;

class Solution {

    private void solve(int[] nums,
                       List<Integer> curr,
                       boolean[] used,
                       List<List<Integer>> ans) {

        // Base case
        if (curr.size() == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // Skip already selected elements
            if (used[i]) {
                continue;
            }

            // Pick
            curr.add(nums[i]);
            used[i] = true;

            // Explore
            solve(nums, curr, used, ans);

            // Backtrack
            curr.remove(curr.size() - 1);
            used[i] = false;
        }
    }

    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        solve(nums, curr, used, ans);

        return ans;
    }
}