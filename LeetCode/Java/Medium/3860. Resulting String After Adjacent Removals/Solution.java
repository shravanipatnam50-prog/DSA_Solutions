
class Solution {
    public String resultingString(String s) {

        boolean found = true;

        while (found) {

            found = false;

            for (int i = 0; i < s.length() - 1; i++) {

                int diff = Math.abs(
                    s.charAt(i) - s.charAt(i + 1)
                );

                if (diff == 1 || diff == 25) {

                    s = s.substring(0, i) +
                        s.substring(i + 2);

                    found = true;

                    break;
                }
            }
        }

        return s;
    }
}
