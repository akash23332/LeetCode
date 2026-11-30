class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix=new int[nums.length];
        int product=nums[0];
        prefix[0]=1;
        for(int i=1;i<prefix.length;i++){
            prefix[i]=product;
            product*=nums[i];
            
        }
        int[] sufix=new int[nums.length];
        product=nums[nums.length-1];
        sufix[nums.length-1]=1;
        
        for(int i=sufix.length-2;i>=0;i--){
            sufix[i]=product;
            product*=nums[i];
        }
        for(int i=0;i<sufix.length;i++){
            prefix[i]*=sufix[i];
        }
        return prefix;


        
    }
}