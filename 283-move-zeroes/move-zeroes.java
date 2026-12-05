class Solution {
    public void moveZeroes(int[] nums) {
        int officer = 0;
        int cm = 0;
        while(cm<nums.length){
            if(nums[cm] == 0){
                cm++;
            }
            else if(nums[cm]!=0){
                nums[officer] = nums[cm];
                if(officer!=cm){
                    nums[cm] = 0;

                }
                
                cm++;
                officer++;
            }
        }
        
    }
}