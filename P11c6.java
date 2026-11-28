import java.util.Scanner;

class RowSumThread extends Thread {
    private final int[] row;
    private final int rowIndex;
    private int sum = 0;

    public RowSumThread(int rowIndex, int[] row) {
        this.rowIndex = rowIndex;
        this.row = row;
    }

    @Override
    public void run() {
        for (int v : row) {
            sum += v;
        }
    }

    public int getRowIndex() {
        return rowIndex;
    }

    public int getSum() {
        return sum;
    }
}

public class P11c6 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows (m) and columns (n): ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] matrix = new int[m][n];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        RowSumThread[] threads = new RowSumThread[m];
        for (int i = 0; i < m; i++) {
            threads[i] = new RowSumThread(i, matrix[i]);
            threads[i].start();
        }

        for (RowSumThread t : threads) {
            t.join();
            System.out.println("Sum of row " + t.getRowIndex() + " = " + t.getSum());
        }
        sc.close();
    }
}
