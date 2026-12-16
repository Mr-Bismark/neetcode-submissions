class Solution {
    public int findDuplicate(int[] nums) {

        int duplicate = nums[0];
        for( int i = 0; i < nums.length -1; i++){
            for(int j = i + 1; j < nums.length; j++){
                if(nums[j] == nums[i]){
                    return nums[i];
                }
            }
            duplicate = nums[i];
        }
        return duplicate;
    }
}
