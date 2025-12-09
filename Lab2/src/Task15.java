//Бирило Роман
//15.Найти максимальное из чисел, встречающихся в заданной матрице ровно два раза.

import java.util.Scanner;
import java.util.HashSet;
import java.util.Arrays;
public class Task15 {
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

        HashSet<Integer> only_two_times = new HashSet<>();

        long count;
        for (int i =0; i< rows; i ++){
            for (int j =0; j< cols; j ++){
                int number = matrix[i][j];
                count=0;
                for(int v= 0; v< rows; v++){
                    count += Arrays.stream(matrix[v]).filter(x-> x == number).count();
                }
                if(count==2)
                    only_two_times.add(matrix[i][j]);
            }
        }
        int max=0;
        for(int num: only_two_times){
            if(num>max)
                max=num;
        }
        System.out.println("Максимальное число, встречающееся ровно два раза:"+ max);
    }
}
