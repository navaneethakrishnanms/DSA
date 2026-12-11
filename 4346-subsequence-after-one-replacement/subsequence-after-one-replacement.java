class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }

        int a = 0; 
        int b = 0; 

        for (char ch : t.toCharArray()) {
            
            int nextB = (b < n && ch == s.charAt(b)) ? b + 1 : b;
            b = Math.max(a + 1, nextB);

            if (a < n && ch == s.charAt(a)) {
                a++;
            }
        }

        return b >= n;
    }
}
