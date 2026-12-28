class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int[] covered = new int[n];
        int current = 0;
        for (int i = 0; i < n; i++) {
            current += diff[i];
            covered[i] = current;
        }

        int added = 0;
        int i = 0;
        while (i < n) {
            if (covered[i] > 0) {
                i++;
            } else {
                added++;
                i += 3;
            }
        }

        return added;
    }
}