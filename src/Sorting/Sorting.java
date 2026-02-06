package Sorting;

import java.sql.SQLOutput;

public class Sorting {
    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private static void printArray(int[] arr){
        for (int i: arr)
            System.out.print(i + " ");
        System.out.println();
    }
    public static void bubbleSort(int[] arr){
        for (int i = 1; i < arr.length; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
//                System.out.println("ALREADY SORTED");
                return;
            }
        }
    }
    public static void selectionSort(int[] arr){
        for(int i=0; i< arr.length;i++){
            int minimum = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j] < arr[minimum]){
                    minimum = j;
                }
            }
            swap(arr, i,minimum);
        }
    }
    public static void insertionSort(int[] arr){

    }
    public static void main(String[] args) {
        int[] arr = {5,1,4,2,3};
        printArray(arr);
        selectionSort(arr);
        printArray(arr);
    }
}
