package org.example;

public class Arrays {
    public static void main(String[] args) {
        //An array of strings
        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
        System.out.println("Print the element with index 3 in cars = " + cars[3]); //accessing the element

        //An array of integers
        int[] myNum = {10, 20, 30, 40};
        myNum[0] = 2; //changing an array element
        System.out.println("View the element with index '0' in myNum = " + myNum[0]);
        System.out.println("The length of myNum array is: " + myNum.length);
        System.out.println("Looping and Printing all the elements in myNum array");
        for (int i = 0; i < myNum.length; i++) {
            System.out.println(myNum[i]);
        }

        //creating an array with the new keyword
        String[] colors = new String[4]; //size is 4
        colors[0] = "red";
        colors[1] = "green";
        colors[2] = "yellow";
        colors[3] = "blue";

        //However, if you already know the values, you don't need to write new
        //with new
        String[] phones = new String[] {"samsung", "techno", "infinix"};
        //without new
        String[] biro = {"bic", "lucky", "leo smart"};
        System.out.println("Looping and printing all the elements in biro array");
        for (int i = 0; i < biro.length; i++) {
            System.out.println(biro[i]);
        }

        //calculate the sum of the array
        int[] integers = {1, 5, 20, 50};
        int sum = 0;

        for (int i = 0; i < integers.length; i++) {
            sum += integers[i];
        }
        System.out.println("The sum of this array is: " + sum);


        //Looping with for-each
        String[] objects = {"books", "phones", "bags", "fans"};
        System.out.println("Print the elements in objects array");
        for (String obj : objects) {
            System.out.println(obj);
        }
        //This means for each String obj in Objects
    }
}
