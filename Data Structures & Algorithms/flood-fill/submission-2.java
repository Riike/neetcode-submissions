class Solution {
    int startingColor;

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        startingColor = image[sr][sc];

        dfs(image, sr, sc, color);
        return image;
    }

    private void dfs(int[][] image, int sr, int sc, int color) {
        if (sr < 0 || sc < 0 || sr == image.length || sc == image[0].length
            || image[sr][sc] != startingColor) {
            return;
        }

        if (image[sr][sc] != startingColor || image[sr][sc] == color)
            return;
        image[sr][sc] = color;

        dfs(image, sr + 1, sc, color);
        dfs(image, sr, sc + 1, color);
        dfs(image, sr - 1, sc, color);
        dfs(image, sr, sc - 1, color);

        return;
    }
}