class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        ArrayList<Boolean> ans =new ArrayList<>();
        for(int i=0;i<l.length;i++){
            ans.add(arr(nums,l[i],r[i]));
        }
       
        return ans;
    }
   

    public boolean arr(int[] nums,int i,int j){
        


        int[] n =new int[j-i+1];
        for(int k=i;k<=j;k++){
            n[k-i]=nums[k];
        }
        Arrays.sort(n);
        int d=n[1]-n[0];
        for(int k=1;k<n.length-1;k++){
            if(n[k+1]-n[k]!=d){
                return false;
            }
        }
        return true;


    }
}