
class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;

        int sum = 1;
        int up = 0, down = 0, peak = 0;

        for (int i = 1; i < n; i++) {

            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;

                sum += 1 + up;
            }

            else if (ratings[i] == ratings[i - 1]) {
                up = 0;
                down = 0;
                peak = 0;

                sum += 1;
            }

            else {
                up = 0;
                down++;

                sum += 1 + down;

                if (peak >= down) {
                    sum--;
                }
            }
        }

        return sum;
    }
}
