package org.example;
import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayMethods {
    public static void main(String[]args)
    {
        //sort array
        int[]arr={7,4,6,8,9,4,2};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        //print array
        int[]num;
        num=new int[5];
        num[0]=1;
        num[1]=2;
        num[2]=3;
        num[3]=4;
        num[4]=5;

        System.out.println(Arrays.toString(num));

        //compare array
        int[]arr1={1,2,3};
        int[]arr2={1,2,3};
        System.out.println(Arrays.equals(arr1,arr2));

        //fill array
        int[]arr3=new int[5];
        Arrays.fill(arr3,100);
        System.out.println(Arrays.toString(arr3));

        //search element(binary search)
        int[]arr4={11,22,33,44,55,66};
        int index=Arrays.binarySearch(arr4,22);
        System.out.println(index);

        //convert array to string
        int[]arr6=new int[5];
        arr6[0]=22;
        arr6[1]=33;
        arr6[2]=44;
        arr6[3]=55;
        arr6[4]=66;
        String str=Arrays.toString(arr6);
        System.out.println(str);

        //array property length
        int[]arr7={1,2,3,4,5};
        System.out.println(arr7.length);







    }


}
