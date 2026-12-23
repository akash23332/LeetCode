class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Stack<Integer> st=new Stack<>();
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<students.length;i++){
            q.add(students[i]);
        }
        for(int i=sandwiches.length-1;i>=0;i--){
            st.push(sandwiches[i]);
        }
        int count=0;
        while(!q.isEmpty() && count<q.size()){
            int a1=q.poll();
            if(a1==st.peek()){
                st.pop();
                count=0;
                

            }else{
                q.add(a1);count++;
            }
        }
        return q.size();
        
    }
}