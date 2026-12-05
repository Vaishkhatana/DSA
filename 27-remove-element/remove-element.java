class Solution {
    public int removeElement(int[] nums, int val) {
        int k =0;
        int officer=0;
        int cm =0;

        while(cm<nums.length){
            if(nums[cm] == val){
                cm++;
            }
            else if(nums[cm]!=val){
                nums[officer] = nums[cm];
                cm++;
                officer++;
                k++;


            }
        }

        return k;
        
    }
}