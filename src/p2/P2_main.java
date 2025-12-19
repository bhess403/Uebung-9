package p2;

public class P2_main {
    public static int[][] grid = {{0, -1, 0}, {0, 0, -1}, {0, 0, -1}};

    public static void main(String[] args) {


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == 0) {
                    grid[i][j] = countNeighbors(i, j);
                }
            }
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                System.out.print("[" + grid[i][j] + "]");
            }
            System.out.println();
        }
    }

    public static int countNeighbors(int row, int column) {
        int count = 0;
        for (int s = row - 1; s <= row + 1; s++) {
            for (int t = column - 1; t <= column + 1; t++) {
                if (s >= 0 && s < 3 && t >= 0 && t < 3) {
                    if (!(s == row && t == column)) {
                        if (grid[s][t] == -1) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
}
