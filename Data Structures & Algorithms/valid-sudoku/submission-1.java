class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Character, Set<Integer>> row = new HashMap<>();
        HashMap<Character, Set<Integer>> col = new HashMap<>();
        HashMap<Character, Set<Integer>> square = new HashMap<>();

        // 3X3 = board[inpa]
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                char c = board[i][j];
                if (c == '.') {
                    continue;
                }

                int sq = (i / 3) * 3 + (j / 3);

                if ((row.containsKey(c) && row.get(c).contains(i))
                    || (col.containsKey(c) && col.get(c).contains(j))
                    || (square.containsKey(c) && square.get(c).contains(sq))) {
                    return false;
                } else {
                    row.computeIfAbsent(c, k -> new HashSet<>()).add(i);

                    col.computeIfAbsent(c, k -> new HashSet<>()).add(j);

                    square.computeIfAbsent(c, k -> new HashSet<>()).add(sq);
                }
            }
        }

        return true;
    }
}
