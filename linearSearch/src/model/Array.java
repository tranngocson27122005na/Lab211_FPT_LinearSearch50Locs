package model;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array {

    private int[] arr;

    public Array(int[] arr) {
        this.arr = arr;
    }
   
    private static final Scanner sc = new Scanner(System.in);

    public Array(int n) {
        arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = new Random().nextInt(arr.length);
//            System.out.print("Enter element "+ (i+1) + ": ");
//            arr[i] = sc.nextInt();
        }
    }

    public int linearSearch(int key) {
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
//                index = i;
                return i; // Trả về luôn cái giá trị cần tìm. đầu tiên.
            }
        }
        return index;
    }

    
     // ✅ Linear Search in tất cả vị trí
    public void linearSearchAll(int key) {
        boolean found = false;
        System.out.print("Find at index: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.print(i + " ");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Value not found!");
        } else {
            System.out.println(); // xuống dòng
        }
        
    }
    
    
    
    public void displayArray() {
        System.out.println("Array: " + Arrays.toString(arr));
    }
}
