//Бирило Роман
//5.После каждого слова текста, заканчивающегося заданной под¬строкой,
//вставить указанное слово.

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Введите текст:");
        String text = in.nextLine();


        System.out.print("Введите подстроку:");
        String substr = in.nextLine();

        System.out.print("Введите слово для вставки:");
        String word = in.nextLine();

        String[] words = text.split("[\\s,\\.]+");

        String result="";
        for (String w : words) {
            if (w.toLowerCase().endsWith(substr.toLowerCase())) {
                result+= w + " " + word + " ";
            }
            else {
                result+=w+" ";
            }
        }
        System.out.println("Результат:" + result);



    }
}