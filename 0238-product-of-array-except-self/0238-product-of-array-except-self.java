class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix=new int[nums.length];
        int product=nums[0];
        prefix[0]=1;
        for(int i=1;i<prefix.length;i++){
            prefix[i]=product;
            product*=nums[i];
            
        }
        
        product=nums[nums.length-1];
        
        
        for(int i=prefix.length-2;i>=0;i--){
            prefix[i]*=product;
            product*=nums[i];
        }
       
        return prefix;


        
    }
}