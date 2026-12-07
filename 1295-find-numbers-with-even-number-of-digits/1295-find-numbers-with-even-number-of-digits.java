class Solution {
    public int findNumbers(int[] nums) {

        int even=0,count=0,num=0;
        for(int i=0;i<nums.length;i++){
            num=nums[i];
            while(num!=0){
                num=num/10;
                count+=1;
            }
            if(count%2==0){
                even+=1;
            }
            count=0;
        }
        
        return even;
    }
}