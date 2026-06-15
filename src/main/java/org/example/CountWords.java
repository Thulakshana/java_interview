package org.example;
import java.util.Scanner;
public class CountWords {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER SENTENCE: ");
        String sentence=sc.nextLine();
        String[]words=sentence.trim().split("\\s+");
        System.out.println("words count: "+words.length);

    }

}
