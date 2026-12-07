class Solution {
    public int dominantIndex(int[] nums) {
        int n = nums.length;
        int[] copy = new int[n];
        copy = Arrays.copyOf(nums, n);
        Arrays.sort(copy);
        int max = copy[n - 1];
        int ans =0;
        for (int i = 0; i < n; i++) {
            if(nums[i]==max)ans  = i;
            else{
                if(nums[i]>max/2){
                    ans=-1;
                    break;
                }
            }
            
        }
        return ans;
    }
}