import java.util.Scanner;

class Matrix {
    int rows, cols;
    int[][] mat;

    // Constructor to initialize matrix dimensions
    public Matrix(int r, int c) {
        rows = r;
        cols = c;
        mat = new int[rows][cols];
    }

    // Function to input matrix elements
    void inputMatrix() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements of " + rows + "x" + cols + " matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
    }

    // Function to multiply two matrices
    static Matrix Mul(Matrix a, Matrix b) {
        if (a.cols != b.rows) {
            System.out.println("Matrix multiplication not possible!");
            return null;
        }

        Matrix result = new Matrix(a.rows, b.cols);

        for (int i = 0; i < a.rows; i++) {
            for (int j = 0; j < b.cols; j++) {
                result.mat[i][j] = 0;
                for (int k = 0; k < a.cols; k++) {
                    result.mat[i][j] += a.mat[i][k] * b.mat[k][j];
                }
            }
        }
        return result;
    }

    // Function to print matrix
    void printMatrix() {
        System.out.println("Matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for first matrix
        System.out.print("Enter rows and cols of first matrix: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        Matrix m1 = new Matrix(r1, c1);
        m1.inputMatrix();

        // Input for second matrix
        System.out.print("Enter rows and cols of second matrix: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        Matrix m2 = new Matrix(r2, c2);
        m2.inputMatrix();

        // Multiply and print result
        Matrix result = Matrix.Mul(m1, m2);
        if (result != null) {
            System.out.println("Result of multiplication:");
            result.printMatrix();
        }
    }
}
