class Solution {
    public void solve(char[][] board) {
    int m = board.length;
    int n = board[0].length;
    Queue<Integer> q = new LinkedList<>();
    for (int i = 0; i < m; i++) {
    if (board[i][0] == 'O') {
    board[i][0] = '#';
    q.add(i * n);
            }
    if (board[i][n - 1] == 'O') {
    board[i][n - 1] = '#';
    q.add(i * n + n - 1);
            }
        }
    for (int j = 0; j < n; j++) {
    if (board[0][j] == 'O') {
    board[0][j] = '#';
    q.add(j);
            }
    if (board[m - 1][j] == 'O') {
    board[m - 1][j] = '#';
    q.add((m - 1) * n + j);
            }
        }
    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};
    while (!q.isEmpty()) {
    int pos = q.poll();
    int r = pos / n;
    int c = pos % n;
    for (int k = 0; k < 4; k++) {
    int nr = r + dr[k];
    int nc = c + dc[k];
    if (nr >= 0 && nr < m &&
    nc >= 0 && nc < n &&
    board[nr][nc] == 'O') {
    board[nr][nc] = '#';
    q.add(nr * n + nc);
                }
            }
        }
    for (int i = 0; i < m; i++) {
    for (int j = 0; j < n; j++) {
    if (board[i][j] == 'O') {
    board[i][j] = 'X';
                }
    else if (board[i][j] == '#') {
    board[i][j] = 'O';
                }
            }
        }
    }
}
    
    
