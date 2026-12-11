class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int small = 1;
		int maximumNumber = 0;

		//int coco = Math.round(1/2f);

		for(int i = 0; i < piles.length; ++i) {
			if(piles[i] > maximumNumber) {
				maximumNumber = piles[i];
			}

		}
        int mid = 0;
		while(small <= maximumNumber) {

			mid = small + (maximumNumber -  small) / 2;
            long result = 0;
            
			for(int p : piles) {

				result += ((long)p + mid - 1) / mid;
			}

			if(result > h) {
				small = mid + 1;
			} else{
			    maximumNumber = mid - 1;
			}

		}



		//System.out.println(maximumNumber);
		return small;
    }
}
