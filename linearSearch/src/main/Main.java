
package main;

import model.Array;
import validation.Validation;

public class Main {

    public static void main(String[] args) {
        System.out.println("Enter number of array:");
        int n = Validation.checkInput();

        Array ls = new Array(n); // lúc này sẽ nhập từng phần tử
        ls.displayArray();

        System.out.println("Enter search value:");
        int s = Validation.checkValue();

        // int index = ls.linearSearchAll(s);
        
         ls.linearSearchAll(s); //In tất cả các phần tử có trong mảng.
//        if (index == -1) {
//            System.out.println("Value not found!");
//        } else {
//            System.out.println("Find at index: " + index);
//        }
    }
    
    
}//end class.




/*package main;

import model.Array;
import utils.Validation;

public class Main {

    public static void main(String[] args) {
        System.out.println("Enter number of array:");
        int n = Validation.checkInput();
        System.out.println("Enter search value:");
        int s = Validation.checkValue();
        
        Array ls = new Array(n);
        ls.displayArray();
        
        if (ls.linearSearch(s) == -1) {
            System.out.println("Value not found!");
        } else {
            System.out.println("Find at index : " + (ls.linearSearch(s)));
        }
    }
}*/
