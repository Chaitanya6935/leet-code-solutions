class Solution {
    public int reverse(int x) {

        int num=0,num1=x;
        int rev=0;

            while(x!=0)
            {
                num = x%10;
                if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && num > 7)) {
                return 0;
            }

           
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && num < -8)) {
                return 0;
            }

                rev = rev*10+num;
                x/=10;  
            }
        if(rev<Integer.MIN_VALUE || rev>Integer.MAX_VALUE){
            return 0;
        }
        return rev;
 
    }
}