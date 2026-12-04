class Solution {
    int ROWS;
    int COLS;
    HashSet<List<Integer>> visited;
    int startingColor;

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        ROWS = image.length;
        COLS = image[0].length;
        visited = new HashSet<>();
        startingColor = image[sr][sc];

        dfs(image, sr, sc, color);
        return image;
    }

    private void dfs(int[][] image, int sr, int sc, int color) {
        if (sr < 0 || sc < 0 || sr == ROWS || sc == COLS || visited.contains(List.of(sr, sc))
            || image[sr][sc] != startingColor) {
            return;
        }
        image[sr][sc] = color;

        visited.add(List.of(sr, sc));
        dfs(image, sr + 1, sc, color);
        dfs(image, sr, sc + 1, color);
        dfs(image, sr - 1, sc, color);
        dfs(image, sr, sc - 1, color);
        visited.remove(List.of(sr, sc));

        return;
    }
}