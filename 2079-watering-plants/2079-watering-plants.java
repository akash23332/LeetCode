class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int i=0;
        int count=0;
        int c=capacity;
        
        while(i<plants.length){
            if(plants[i]<=capacity){
                capacity=capacity-plants[i];
                count+=1;
            }else{
                count+=(i*2)+1;
                capacity=c-plants[i];
            }
            i++;

        }
        return count;
    }
}