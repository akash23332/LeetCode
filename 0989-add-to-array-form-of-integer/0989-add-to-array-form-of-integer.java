class Solution {

    public List<Integer> addToArrayForm(int[] num, int k) {
        ArrayList<Integer> ans=new ArrayList<>();
        int carry=0;
        int i=num.length-1;
        while(i>=0 ||k!=0 || carry!=0){
            int a1=0;
            if(i>=0){
                 a1=num[i];
                 i--;
            }
        
            
            int b1=k%10;
            k=k/10;
            int c1=a1+b1+carry;
            carry=0;
           
                carry=c1/10;
                ans.add(c1%10);
                
         
                
            
            
      
       

        
    }
    
    Collections.reverse(ans);
    return ans;
    }
}