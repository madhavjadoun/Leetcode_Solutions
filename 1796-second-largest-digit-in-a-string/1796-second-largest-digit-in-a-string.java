class Solution {
    public int secondHighest(String s) {
        int f = -1;
        int g = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int num = ch - '0';
                if (num > f) {
                    g = f;
                    f = num;
                    if (g == 8) {
                        return 8;
                    }
                } else if (num < f && num > g) {
                    g = num;
                    if (g == 8) {
                        return 8;
                    }
                }
            }
        }

        return g;
    }
}
