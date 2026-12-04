class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int i=0;
        int j=0;
        int l=0;
        while(j<s.length()){
            char ch=s.charAt(j);
           if(!set.contains(ch)){
            set.add(ch);
            l=Math.max(l,j-i+1);
            j++;
            }
            else{
                // while(s.charAt(i)!=ch){
                set.remove(s.charAt(i));
                    i++;
                    
                    
                // }
            }
        }
        return l;
    }
}