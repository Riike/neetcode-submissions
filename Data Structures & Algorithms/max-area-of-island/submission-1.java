class Solution {
    // Set<List<Integer>> visited;
    int area;
    public int maxAreaOfIsland(int[][] grid) {
        // visited = new HashSet<>();
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    area = 0;
                    dfs(grid, i, j);
                    count = Math.max(area, count);
                }
            }
        }
        return count;
    }

    private void dfs(int[][] grid, int i, int j) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0)
            return;

        if (grid[i][j] == 1) {
            area += 1;
        }
        // int count = grid[i][j] == 1 ? 1 : 0;
        grid[i][j] = 0;
        // visited.add(List.of(i, j));

        dfs(grid, i + 1, j);
        dfs(grid, i, j + 1);
        dfs(grid, i - 1, j);
        dfs(grid, i, j - 1);

        return;

        // visited.remove(List.of(i, j));
        // return count;
    }
}
