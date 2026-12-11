class Solution {
    public int majorityElement(int[] nums) {
        int A=0;
        int B=0;
        for(int i=0;i<nums.length;i++){
            if(B==0){
                A=nums[i];
            }
            if(A==nums[i]){
                B++;
            }else{
                B--;
            }
        }
        return A;
    }
}