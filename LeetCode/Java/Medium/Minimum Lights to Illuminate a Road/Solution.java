class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedily install additional bulbs
        int count = 0;
        int active = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Already illuminated
            if (active > 0 || i <= extraRight) {
                continue;
            }

            // Install a bulb at i + 1
            count++;

            int position = Math.min(n - 1, i + 1);
            extraRight = position + 1;
        }

        return count;
    }
}