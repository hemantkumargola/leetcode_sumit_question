class Solution {
    public int removeElement(int[] arr, int val) {
        int n = arr.length;
        int idxs =0;
        for(int i =0;i<n;i++){
            if(arr[i]!=val){
                arr[idxs]=arr[i];
                idxs++;

            }
            

        }
    return idxs;
    }
}

/*Time Complexity: O(n)
Auxiliary Space: O(1) */