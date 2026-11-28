class Solution {
    public int jump(int[] nums) {
        int j = nums.length - 1;
        int count = 0;

        while(j > 0){
            for(int i = 0; i < j; i++){

                if(i + nums[i] >= j){
                    j = i;
                    count++;
                    break;
                }
            }
        }

        return count;
    }
}