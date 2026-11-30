class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n = nums.length;
        int res [] =  new int[2*n];
        int i;
        for(i=0;i<n;i++){
            res[i]=nums[i];
        }
        int r = n-1;
        for(int j=i;j<2*n;j++){
            res[j]=nums[r];
            r--;
        }
        return res;
    }
}