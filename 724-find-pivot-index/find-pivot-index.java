
class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            int left=0;
            int right=0;
            for(int j=0;j<i;j++){
                left=left+nums[j];
            }
            for(int k=i+1;k<n;k++){
                right=right+nums[k];
            }
            if(left==right){
              return i;
            }
        }
        return -1;
    }
}
/*
class Solution{
    public int pivotIndex(int[] nums){
        int n=nums.length;
        int []prefix=new int[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        for(int i=0;i<n;i++){
            int left=(i==0)?0:prefix[i-1];
            int right=prefix[n-1]-prefix[i];
            if(left==right){
                return i;
            }
        }
        return -1;
    }
}
*/