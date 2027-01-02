class Solution {
    public void helper(List<List<String>> ans, int n, char[][] matrix, int r) {
        if (n == r) {
            List<String> str = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String s = "";
                for (int j = 0; j < n; j++) {
                    s += matrix[i][j];
                }
                str.add(s);
            }
            ans.add(str);
            return;
        }

        for (int i = 0; i < n; i++) {
            if (matrix[r][i] == '.') {
                if (check(matrix, n, r, i)) {
                    matrix[r][i] = 'Q';
                    helper(ans, n, matrix, r + 1);
                    matrix[r][i] = '.';
                }
            }

        }

    }

    public boolean check(char[][] matrix, int n, int i, int j) {
        for (int k = i-1; k > -1; k--) {
            if (matrix[k][j] == 'Q') {
                return false;
            }
        }
        int r = i-1;
        int c = j-1;

        while (r >= 0 && c >= 0) {
            if (matrix[r][c] == 'Q') {
                return false;
            }
            r--;
            c--;
        }
        r = i-1;
        c = j+1;
        while (r >= 0 && c < n) {
            if (matrix[r][c] == 'Q') {
                return false;
            }
            r--;
            c++;
        }
        return true;
    }

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();
        char[][] matrix = new char[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = '.';
            }
        }
        helper(ans, n, matrix, 0);
        return ans;
    }
}