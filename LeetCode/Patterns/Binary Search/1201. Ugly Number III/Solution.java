
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        int count = 0;

        for (int i = 1; ; i++) {

            if (i % a == 0 || i % b == 0 || i % c == 0) {

                count++;

                if (count == n) {
                    return i;
                }
            }
        }
    }
}
