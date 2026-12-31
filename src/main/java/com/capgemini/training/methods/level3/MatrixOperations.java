package com.capgemini.training.methods.level3;

public class MatrixOperations {
    public static double[][] createRandomMatrix(int rows, int cols) {
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = (int) (Math.random() * 10);
            }
        }
        return matrix;
    }

    public static double[][] add(double[][] a, double[][] b) {
        int rows = a.length, cols = a[0].length;
        double[][] res = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[i][j] = a[i][j] + b[i][j];
            }
        }
        return res;
    }

    public static double[][] subtract(double[][] a, double[][] b) {
        int rows = a.length, cols = a[0].length;
        double[][] res = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[i][j] = a[i][j] - b[i][j];
            }
        }
        return res;
    }

    public static double[][] multiply(double[][] a, double[][] b) {
        int rows = a.length, cols = b[0].length, common = a[0].length;
        double[][] res = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < common; k++) {
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }

    public static double[][] transpose(double[][] m) {
        int rows = m.length, cols = m[0].length;
        double[][] res = new double[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[j][i] = m[i][j];
            }
        }
        return res;
    }

    public static double determinant2x2(double[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    public static double determinant3x3(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
                - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
                + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    public static double[][] inverse2x2(double[][] m) {
        double det = determinant2x2(m);
        if (det == 0) {
            return null;
        }
        return new double[][]{
                {m[1][1] / det, -m[0][1] / det},
                {-m[1][0] / det, m[0][0] / det}
        };
    }

    public static double[][] inverse3x3(double[][] m) {
        double det = determinant3x3(m);
        if (det == 0) {
            return null;
        }
        double[][] t = transpose(m);
        double[][] inv = new double[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                double[][] minor = new double[2][2];
                int r = 0;
                for (int row = 0; row < 3; row++) {
                    if (row == i) {
                        continue;
                    }
                    int c = 0;
                    for (int col = 0; col < 3; col++) {
                        if (col == j) {
                            continue;
                        }
                        minor[r][c++] = t[row][col];
                    }
                    r++;
                }
                double sign = ((i + j) % 2 == 0) ? 1 : -1;
                inv[i][j] = sign * determinant2x2(minor) / det;
            }
        }
        return inv;
    }

    public static void display(double[][] m) {
        if (m == null) {
            System.out.println("Inverse does not exist (determinant is 0)");
            return;
        }
        for (double[] row : m) {
            for (double val : row) {
                System.out.printf("%8.2f", val);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        double[][] a = createRandomMatrix(3, 3);
        double[][] b = createRandomMatrix(3, 3);
        System.out.println("Matrix A:");
        display(a);
        System.out.println("Matrix B:");
        display(b);
        System.out.println("Addition:");
        display(add(a, b));
        System.out.println("Subtraction:");
        display(subtract(a, b));
        System.out.println("Multiplication:");
        display(multiply(a, b));
        System.out.println("Transpose of A:");
        display(transpose(a));
        System.out.println("Determinant of A: " + determinant3x3(a));
        System.out.println("Inverse of A:");
        display(inverse3x3(a));
    }
}
