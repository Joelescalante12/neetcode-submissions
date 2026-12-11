class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end  = 0;
        
        
        for(int pile : piles){
            if(pile > end){
                end = pile;
            }
        }
        
        
        while(start <= end){
            
            int mid = start + (end - start) / 2;
            
            long k = 0;
            
            for(int p : piles){
                k += ((long)p + mid - 1) / mid;
            }
            
            
            if(k > h){
                start = mid + 1;
            }
            
            else if (k <= h){
                end = mid - 1;
            }
            
            

        }
        
        return start;
    }
}
