class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    List<Integer> curr=new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        boolean[] flag=new boolean[nums.length];
        perm(nums,flag);
        return ans;
    }
    public void perm(int[] nums,boolean[] flag){
        if(curr.size()==nums.length){
            ans.add(new ArrayList<>(curr));

        }
        for(int i=0;i<nums.length;i++){
            if(!flag[i]){
                curr.add(nums[i]);
                flag[i]=true;
                perm(nums,flag);
                curr.remove(curr.size()-1);
                flag[i]=false;
                
            }
        }
    }
}