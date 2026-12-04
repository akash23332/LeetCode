class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    List<Integer> a=new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        boolean[] checked=new boolean[nums.length];
        helper(nums,checked);
        return ans;
    }
    public void helper(int[] nums,boolean[] checked){
        if(a.size()==nums.length){
            ans.add(new ArrayList<>(a));
        }
        for(int i=0;i<nums.length;i++){
            if(!checked[i]){
                a.add(nums[i]);
                checked[i]=true;
                helper(nums,checked);
                a.remove(a.size()-1);
                checked[i]=false;
            }
        }
    }
}