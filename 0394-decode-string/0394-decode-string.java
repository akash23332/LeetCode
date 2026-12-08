class Solution {
    public String decodeString(String s) {
        Stack<Integer> num=new Stack<>();
        Stack<String> S=new Stack<>();
        int n=0;
        String curr="";

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                n = n * 10 + (ch - '0');
            }else if(ch=='['){
                num.push(n);
                S.push(curr);
                n=0;
                curr="";
            }
            else if(ch==']'){
            String prev=S.pop();
            int times=num.pop();
            for(int j=0;j<times;j++){
                prev+=curr;

            }
            curr=prev;

        }
        else{
            curr+=ch;
        }
       
        
        
        
    }
     return curr;
}
}