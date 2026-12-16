class Solution {
    public int findDuplicate(int[] nums) {

        int[] stats = new int[nums.length];
        for( int i = 0; i < nums.length; i++){
            int idx = nums[i] -1 ;
            stats[idx]++;
            if(stats[idx] > 1){
                return nums[i];
            }
        }
        return stats[0];
    }
}
