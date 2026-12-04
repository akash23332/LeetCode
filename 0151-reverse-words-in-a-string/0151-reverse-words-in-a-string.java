class Solution {
    public String reverseWords(String s) {
        String[] ch=s.trim().split("\\s+");
        for(int i=0;i<ch.length/2;i++){
            String temp=ch[i];
            ch[i]=ch[ch.length-i-1];
            ch[ch.length-i-1]=temp;
        }   
        String a="";
        for(int i=0;i<ch.length;i++){
            a+=ch[i];
            if(i!=ch.length-1){
                a+=' ';

            }
            
        }    
        
        return a;
    }
}