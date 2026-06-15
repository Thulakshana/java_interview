package org.example;

public class ArrayDisplay {
    public static void main(String[]args){
        //using for loop
        int[]arr1={1,2,3,4,5};
        for(int i=0;i<arr1.length;i++){
            System.out.println(arr1[1]);
        }

        //using foreach loop
        String[]arr2={"mavitha","thulakshana","praveen"};
        for(String srr2:arr2){
            System.out.println(srr2);
        }

        //2d arrays
        int[][]matrix={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){ //matrix[i].length= number of columns in the current row
                System.out.println(matrix[i][j]);
            }



        }





    }
}
