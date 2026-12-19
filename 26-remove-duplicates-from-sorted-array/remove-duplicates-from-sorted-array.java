class Solution {
    public int removeDuplicates(int[] arrs ) {
        int n = arrs.length;
        int j = 0;
        for(int i = 0;i<n;i++){
            if(arrs[i]!=arrs[j]){
                j++;
                arrs[j]=arrs[i];
            }
        }
        return j+1;
        
    }
}