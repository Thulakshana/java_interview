package org.example;
import java.util.Scanner;
public class CountVowelsAndConstant {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter word: ");
        String str=sc.nextLine().toLowerCase();
        int vowel=0;
        int constant=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowel++;
            }else{
                constant++;
            }
        }
        System.out.println("constant count: "+constant);
        System.out.println("vowel count: "+vowel);

    }
}
