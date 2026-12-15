package datastructures;

/**
 * @author sergio
 * @crated 15/12/2026
 */
public class ArrayTest1 {
    public static void main(String[]args){
        //create an array of integer numbers with capacity of 2000
        int[]numbers = new int [2000];
        String[] names = new String[2000];
        //create an array with initial values
        int[] ages = {23, 233, 1, 23};
        //print the number of elements stored in the array
        System.out.println(ages.length);
        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);
        System.out.println(ages[3]);
        //System.out.println(ages[4]);
//access all elements of an array using loops
//automation of the previous access of arrays "ages"
        for (int i = 0; i < ages.length; i++) {
            System.out.println(ages[i]);
        }
    }
}
