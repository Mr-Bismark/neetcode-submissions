class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int p : piles) {
            right = Math.max(right, p);
        }

        while (left < right) {
            int k = left + (right - left) / 2;

            long count = 0;

            for (int p : piles){
                count += (p + k - 1) / k;
            }

            if (count > h){
                left = k + 1;
            } else {
                right = k;
            }
        }

        return left;
    }
}
