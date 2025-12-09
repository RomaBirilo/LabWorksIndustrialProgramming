//Бирило Роман
//1.Поменять местами строку, содержащую элемент с наибольшим значением в матрице
// со строкой, содержащей элемент с наименьшим значением. Вывести на экран получен¬ную матрицу.
// Для каждой строки с нулевым элементом на главной диагонали вывести ее номер и
// значение наибольшего из элементов этой строки.


import java.util.Scanner;
import java.util.Arrays;

public class Task1 {
    public static void main(String[] args) {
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

        int[][] copy_matrix = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            copy_matrix[i] = Arrays.copyOf(matrix[i], matrix[i].length);
        }


        for (int i = 0; i < rows; i++) {
            Arrays.sort(matrix[i]);
        }


        int max = matrix[0][0], min = matrix[0][0];
        int index_max = 0, index_min = 0;

        for (int i = 0; i < rows; i++) {
            if (matrix[i][cols - 1] > max) {
                max = matrix[i][cols - 1];
                index_max = i;
            }
            if (matrix[i][0] < min) {
                min = matrix[i][0];
                index_min = i;
            }
        }

        System.out.println("Строки с нулями на главной диагонали:");
        boolean row_with_zero = false;
        for (int i = 0; i < rows; i++) {
            if (copy_matrix[i][i] == 0) {
                row_with_zero = true;
                System.out.print("Номер строки:" + (i+1) + "\n" +
                        "Максимальный элемент в строке:" + matrix[i][cols-1] + "\n");
            }
        }

        if (!row_with_zero)
            System.out.println("Таких строк нету");


        int[] temp_arr = copy_matrix[index_max];
        copy_matrix[index_max] = copy_matrix[index_min];
        copy_matrix[index_min] = temp_arr;


        System.out.println("Новая матрица:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(copy_matrix[i][j]);
                System.out.print(" ");
            }
            System.out.print('\n');
        }



    }

}