package ex1;

import java.util.Arrays;

public class Ex1 {
    public static void main(String[] args) {
        int[] arrayA = new int[10];
        System.out.println(Arrays.toString(arrayA));

        int[] arrayB = {0, 44, -23, 99, 8, -5, 7, 10, 20, 30};
        System.out.println(Arrays.toString(arrayB));

        int[] arrayC = new int[10];
        for(int i = 0; i < arrayC.length; i++){
            arrayC[i] = i;
        }
        System.out.println(Arrays.toString(arrayC));

        int[] arrayD = new int[10];
        for(int i = 0; i < arrayD.length; i++){
            arrayD[i] = 2*i+2;
        }
        System.out.println(Arrays.toString(arrayD));

        double[] arrayE = new double[10];
        double j = 1;
        for(int i = 0; i < arrayE.length; i++){
            arrayE[i] = Math.pow(j, 2);
            j++;
        }
        System.out.println(Arrays.toString(arrayE));

        int[] arrayF = new int[10];
        for(int i = 0; i < arrayF.length; i++){
            if(i%2==0){
                arrayF[i] = 0;
            }
            else{
                arrayF[i] = 1;
            }
        }
        System.out.println(Arrays.toString(arrayF));

        int[] arrayG = new int[10];
        for(int i = 0; i < arrayG.length / 2; i++){
            arrayG[i] = i;
        }
        int x = 0;
        for(int i = (arrayG.length / 2); i < arrayG.length; i++){
            arrayG[i] = x;
            x++;
        }
        System.out.println(Arrays.toString(arrayG));

        int[] arrayH = new int[10];
        int y = 0;
        for(int i = 0; i < arrayH.length; i++){
            arrayH[i] = y;
            if(i%2==0){
                y +=3;
            }
            else{
                y ++;
            }
        }
        System.out.println(Arrays.toString(arrayH));
    }
}
