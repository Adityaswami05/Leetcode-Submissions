class Solution {
    public boolean hasDuplicate(int[] nums) {
        int f = 0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    f = 1;
                }
            }
        }
        if(f==1)
        {
            return true;
        }
        return false;
    }
}