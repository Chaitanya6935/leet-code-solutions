class Solution {
    public int countDigits(int num) {
        int num1=num,last,count=0;
        while(num1!=0){
            last = num1%10;
            if(num%last==0){
                count+=1;
            } 
            num1/=10;
        }
        return count;
        
    }
}