class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
        int count=0;
        int sum=0;
        int target=threshold*k;
        for(int i=0;i<k;i++){
            sum=sum+nums[i];
        }
        if(sum>=target){
            count++;
        }
        for(int i=k;i<nums.length;i++){
            sum=sum-nums[i-k]+nums[i];
            if(sum>=target){
                count++;
            }
        }
        return count;
    }
}