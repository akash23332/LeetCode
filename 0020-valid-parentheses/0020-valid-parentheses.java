class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='(' || s.charAt(i)=='[' ||s.charAt(i)=='{'){
                st.push(s.charAt(i));
            }else{
                if(st.isEmpty()) return false;
                char ele=st.pop();
                 if(s.charAt(i)==')' && ele!='(' || 
                        s.charAt(i)=='}' && ele!='{' ||
                        s.charAt(i)==']' && ele!='['){
                            return false;
                        }
            }
        }
        return st.isEmpty();
        
    }
}