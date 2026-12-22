
public class Divisionof2darray {
    public static void main(String[] args) {
        int[][] a = {
            {10, 20},
            {30, 40}
        };
        int[][] b = {
            {2, 4},
            {5, 8}
        };
        int[][] c = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                c[i][j] = a[i][j] / b[i][j];
            }
        }
        System.out.println("Division Matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}