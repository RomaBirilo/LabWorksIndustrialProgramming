//Бирило Роман
// Функция представлена в виде своего ряда Тейлора.
// Вычислить приближённое значение суммы этого бесконечного ряда.
// Вычисления заканчивать, когда очередное слагаемое окажется по модулю меньше заданного числа e.
// Вид этого числа определяется  следующим условием:e = 10 в степени -k, где k – натуральное число.
// Функция имеет вид: 1 / (1 + x)^3 = 1 - (2*3)/2 * x + (3*4)/2 * x^2 - (4*5)/2 * x^3 + ... ,  где x ∈ (-1, +1)
// Сравнить полученный результат со значением, вычисленным через стандартные функции.
// Значения x и k ввести с клавиатуры.

import java.util.*;


public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        System.out.print("Введите x и k:");
        double x = in.nextDouble();
        int k = in.nextInt();
        int n = 0;

        double e = Math.pow(10, -k);
        double term,sum=0;

        do
        {
         term = Math.pow(-1,n)*(n+1)*(n+2)*Math.pow(x,n)*0.5;
         sum+=term;
         n++;
        }
        while(Math.abs(term)>e);

        System.out.println("Вывод через встроенные функции:"+Math.round(sum*1000.0)/1000.0);

        double degree=0.1;
        for(int i=0; i < k; i++) {
            degree *= 0.1;
        }
        e=degree;
        sum=0;
        term=0;
        n=0;

        do
        {
            degree=1;
            if(n!=0)
            {
                for(int i=0; i < n; i++)
                {
                    degree*=-1;
                }
            }

            double degree2=1;
            if(n!=0)
            {
                for (int i = 0; i < n; i++)
                {
                    degree2 *= x;
                }
            }

            term = degree*(n+1)*(n+2)*degree2*0.5;
            sum+=term;
            n++;

            if(term<0)
            {
                term*=(-1);
            }

        }
        while(term>e);

        System.out.print("Вывод через свои функции:"+Math.round(sum*1000.0)/1000.0);
        in.close();

    }
}
// Результаты могут немного отличаеися из-за особенностей округления