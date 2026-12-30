class Solution {
    public int search(int[] arr, int target) {
        int lo = 0, hi = arr.length - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            // target mil gaya
            if (arr[mid] == target) {
                return mid;
            }

            // right side sorted hai
            if (arr[mid] <= arr[hi]) {
                if (target > arr[mid] && target <= arr[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            // left side sorted hai
            else {
                if (target >= arr[lo] && target < arr[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
        }
        return -1;
    }
}


// Time Complexity: O(log n)
// Space Complexity: O(1)