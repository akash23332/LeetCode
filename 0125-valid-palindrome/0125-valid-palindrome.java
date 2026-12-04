class Solution {
    public boolean isPalindrome(String s) {
        String n="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isLetter(ch) || Character.isDigit(ch)){
                n+=Character.toLowerCase(ch);
            }
        }
        int i=0;
        int j=n.length()-1;
        while(i<j){

            if(n.charAt(i)!=n.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
        
    }
}