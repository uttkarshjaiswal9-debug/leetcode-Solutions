class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        long totalAppeal = 0;
        long currentAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int charIndex = s.charAt(i) - 'a';
            currentAppeal += i - lastSeen[charIndex];
            lastSeen[charIndex] = i;
            totalAppeal += currentAppeal;
        }

        return totalAppeal;
    }
}