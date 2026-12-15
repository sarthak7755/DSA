class Solution {
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> ans = new ArrayList<>();
        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {
                if (land[i][j] == 1) {
                    int r1 = i;
                    int r2 = j;
                    while (land.length > r1 && land[r1][j] == 1) {
                        r1++;
                    }
                    while (land[0].length > r2 && land[i][r2] == 1) {
                        r2++;
                    }
                    ans.add(new int[] { i, j, r1-1, r2-1});
                    for (int x = i; x < r1; x++) {
                        for (int y = j; y < r2; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}