package ex2;

import java.util.Arrays;

public class App {
    /**
     * Return a sorted array containing all elements
     * shared by l1 and l2.
     * The returned array must have no empty entries.
     * Pre: l1 and l2 are sorted and have no empty entries.
     */
    public static int[] sharedNumbers (int[] l1, int[] l2){
        int[] tempResult = new int[l1.length+l2.length];

        int i1 = 0;
        int i2 = 0;
        int j = 0;
        while (i1 < l1.length && i2 < l2.length) {
            if (l1[i1] < l2[i2]) {
                i1++;
            } else if (l1[i1] > l2[i2]) {
                i2++;
            } else {
                tempResult[j] = l1[i1];
                i1++;
                i2++;
                j++;
            }
        }

        int[] result = new int[j];
        System.arraycopy(tempResult, 0, result, 0, j);

        return result;
    }

    public static void main(String[] args) {
        int[] array1 = {2,4,6,8,10,12,14};
        int[] array2 = {1,2,4,5,6,9,12,17};

        System.out.println(Arrays.toString(sharedNumbers(array1, array2)));
    }
}
