package ex1;

import java.util.Arrays;

public class ArrayTest {
    public static void main(String[] args) {
        int[] arrayIntTest = {4,6,8,2,4};
        System.out.println(sum(arrayIntTest));

        double[] arrayDoubleTest = {4,6,7,2,3};
        System.out.println(sum(arrayDoubleTest));

        int[] arrayTest2 = {2,5,8,10,5};
        int[] sumArrayTest = sumArrays(arrayIntTest, arrayTest2);
        System.out.println(Arrays.toString(sumArrayTest));

        int[] arrayTestUnequal = {2,5,8,10,5, 10, 5};
        int [] sumArrayTestUnequal = sumArraysUnequalLengths(arrayIntTest, arrayTestUnequal);
        System.out.println(Arrays.toString(sumArrayTestUnequal));

        System.out.println(hasUneven(arrayIntTest));
    }

    public static int sum(int[] t){
        int sum = 0;
        for(int i = 0; i < t.length; i++){
            sum += t[i];
        }
        return sum;
    }

    public static double sum(double[] t){
        double sum = 0;
        for(int i = 0; i < t.length; i++){
            sum += t[i];
        }
        return sum;
    }

    public static int[] sumArrays(int[] a, int[] b){
        int sumArrayLength = a.length;
        int[] sumArray = new int[sumArrayLength];
        for(int i = 0; i < sumArrayLength; i++){
            sumArray[i] = a[i] + b[i];
        }
        return sumArray;
    }

    public static int[] sumArraysUnequalLengths(int[] a, int[] b){
        int[] sumArray;
        if(a.length > b.length){
            sumArray = new int[a.length];
            for(int i = 0; i < a.length; i++){
                if(i < b.length){
                    sumArray[i] = a[i] + b[i];
                }
                else{
                    sumArray[i] = a[i];
                }
            }
        }
        else{
            sumArray = new int[b.length];
            for(int i = 0; i < b.length; i++){
                if(i < a.length){
                    sumArray[i] = a[i] + b[i];
                }
                else{
                    sumArray[i] = b[i];
                }
            }
        }
        return sumArray;
    }

    public static boolean hasUneven(int[] t){
        boolean hasUneven = true;
        for(int i = 0; i < t.length; i++){
            if(t[i]%2==0){
                hasUneven = false;
            }
            else{
                hasUneven = true;
            }
        }
        return hasUneven;
    }
}
