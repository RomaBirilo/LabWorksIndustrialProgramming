//Бирило Роман
//29.Упорядочить ее столбцы по неубыванию их первых элементов.

import java.util.Scanner;


public class Task29 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Введите размер матрицы:");

        int rows = in.nextInt();
        int cols = in.nextInt();

        int[][] matrix = new int[rows][cols];
        System.out.println("Заполните матрицу:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = in.nextInt();
            }
        }

        System.out.println("Исходная матрица:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j]);
                System.out.print(" ");
            }
            System.out.print('\n');
        }

        int[][] transposed_matrix = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed_matrix[j][i] = matrix[i][j];
            }
        }

        for(int j=0; j< cols; j++) {
            for (int i = 0; i < cols-j-1; i++) {
                if (transposed_matrix[i][0] > transposed_matrix[i + 1][0]) {
                    int[] temp = transposed_matrix[i + 1];
                    transposed_matrix[i + 1] = transposed_matrix[i];
                    transposed_matrix[i] = temp;
                }
            }
        }

        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                matrix[j][i] = transposed_matrix[i][j];
            }
        }

        System.out.println("Новая матрица:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j]);
                System.out.print(" ");
            }
            System.out.print('\n');
        }




    }
}
