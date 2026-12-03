class Solution {
    public int myAtoi(String s) {

        long n = 0;
        int sign = 1;
        boolean started = false;
        boolean signSeen = false;

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if(ch == ' ' && !started && !signSeen) {
                continue;
            }

            if((ch == '-' || ch == '+') && !started && !signSeen) {
                sign = (ch == '-') ? -1 : 1;
                signSeen = true;
                continue;
            }

            if(ch < '0' || ch > '9') {
                break;
            }

            started = true;

            int digit = ch - '0';

            n = n * 10 + digit;

            if(sign * n > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            if(sign * n < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        }

        return (int)(sign * n);
    }
}