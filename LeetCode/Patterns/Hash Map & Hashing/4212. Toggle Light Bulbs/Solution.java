import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int[] count = new int[101];

        // count frequency
        for(int i = 0; i < bulbs.size(); i++) {

            count[bulbs.get(i)]++;

        }


        List<Integer> ans = new ArrayList<>();

        // take odd frequency bulbs
        for(int i = 1; i <= 100; i++) {

            if(count[i] % 2 != 0) {

                ans.add(i);

            }
        }

        return ans;
    }
}