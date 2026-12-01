
class Solution {

    public boolean palindrome(int i, int j, String s) {
        while (i <= j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public String longestPalindrome(String s) {

        int count = 0;
        int f = 0;
        int l = 0;

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {

                if (palindrome(i, j, s)) {

                    if (j - i + 1 > count) {
                        count = j - i + 1;
                        f = i;
                        l = j;
                    }
                    
                }
                
            }
        }

        return s.substring(f, l + 1);
    }
}
