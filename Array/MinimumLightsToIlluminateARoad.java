
class MinimumLightsToIlluminateARoad {

    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Calculate coverage of existing bulbs
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Find illuminated positions
        boolean[] covered = new boolean[n];

        int count = 0;

        for (int i = 0; i < n; i++) {

            count += diff[i];

            if (count > 0) {
                covered[i] = true;
            }
        }

        // Greedy: install additional bulbs
        int ans = 0;
        int i = 0;

        while (i < n) {

            if (covered[i]) {
                i++;
            } 
            else {
                ans++;
                i += 3;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        MinimumLightsToIlluminateARoad obj =
            new MinimumLightsToIlluminateARoad();

        int[] lights = {0, 0, 0, 0};

        System.out.println(obj.minLights(lights));
    }
}
