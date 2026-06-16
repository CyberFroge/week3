public class Variables {
    public static void main(String[] args){
        //Comments
        //Single-line comments => //
        //Multiline comments => /* */

        //System.out.println("Hello World");
        /*System.out.println("Hello World");*/
        System.out.println("Hello World");

        int age;
        double amount;

        age = 10;
        amount = 100.90;

        // Initialization of a variable
        int number = 25;
        String name = "John Doe";

        //Data types
        //Primitive datatype is one  that is created directly onto the computer memory
        //a. byte => -128 to 127
        //b. short => 32,786 to 32,767
        //c. int => -2,146,483,664 to 2,147,483,641
        //d. long => -9, 000,000,000,000,000,000
        //e. float =>
        //e. double => 15 dp
        //f.
        //g. char => 'A', '4', '@'
        //h. boolean => true / false

        //Non-Primitive data type
        //a. String
        //b. Array
        //c. Classes
        //d. Objecives


        // Types of naming variables
        //Camel case => (myName, whatIsYourAge)
        //Pascal case => (MyName, WhatIsYourAge)
        //Snake case => (my_name, what_is_your_age)
        //Upper case => (MY_NAME, WHAT_IS_YOUR_AGE)


        // Changing one datatype to another is called CASTING
        // Automatic casting
        int a = 10;
        double b = a;

        System.out.println(b);
        // Manual casting
        double c = 10.0;
        int d = (int) c;

        System.out.println(d);


        //using printf

        double salary = 800;

        //int => %d
        //string => %s
        // float or double => %f
        System.out.printf("My name is %s and I am %d years old. I take home %f Ghc", name,  age, salary);

    }
}
