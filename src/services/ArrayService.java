package services;

import java.util.Arrays;

public class ArrayService {
    private final int[] array = {1,2,3,4,5,6,7,8,9,10};

    public void printEven(){
        System.out.println("Массив - " + Arrays.toString(array));
        System.out.print("Четные числа массива: ");
        for(int n : array){
            if(n % 2 == 0) System.out.print(n + " ");
        }
        System.out.println();
    }
}
