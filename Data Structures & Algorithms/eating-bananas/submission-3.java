class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        int l = 1;
        int r = findMax(piles);
        int res = r;

        while (l <= r) {

            int k = l + (r - l) / 2;
            long totalTime = 0;

            for (int p : piles) {
                totalTime += (p + (long) k - 1) / k;
            }

            if (totalTime <= h) {
                res = k;
                r = k - 1;
            } else {
                l = k + 1;
            }
        }

        return res;
    }

    private int findMax(int[] piles) {

        int max = piles[0];

        for (int p : piles) {
            max = Math.max(max, p);
        }

        return max;
    }
}