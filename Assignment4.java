import java.util.*;

public class Assignment4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int f = 1;

        while (f == 1) {
            System.out.println("\nMENU:");
            System.out.println("1. Divide two numbers");
            System.out.println("2. Access array element");
            System.out.println("3. Find length of a string");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    // Divide by zero exception
                    try {
                        System.out.print("Enter numerator: ");
                        int a = input.nextInt();
                        System.out.print("Enter denominator: ");
                        int b = input.nextInt();
                        System.out.println("Result: " + (a / b));
                    } catch (ArithmeticException e) {
                        System.out.println("You shouldn’t divide a number by zero.");
                    }
                    break;

                case 2:
                    // Array index out of bounds exception
                    try {
                        System.out.print("Enter size of array: ");
                        int size = input.nextInt();
                        int[] arr = new int[size];

                        for (int i = 0; i < size; i++) {
                            System.out.print("Enter element " + (i + 1) + ": ");
                            arr[i] = input.nextInt();
                        }

                        System.out.print("Enter the index you want to access: ");
                        int index = input.nextInt();
                        System.out.println("Element at index " + index + " is " + arr[index]);
                    } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("OOPs!!! Array Index out of bounds.");
                    }
                    break;

                case 3:
                    // Null pointer exception
                    try {
                        input.nextLine(); // clear buffer
                        System.out.print("Enter a string (or press Enter to simulate null): ");
                        String str = input.nextLine();

                        if (str.length() == 0) {  // simulate null
                            str = null;
                        }

                        System.out.println("Length of string: " + str.length());
                    } catch (NullPointerException e) {
                        System.out.println("Null Pointer Exception arises!!");
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            System.out.print("\nPress 1 to continue or any other number to exit: ");
            f = input.nextInt();
        }

        System.out.println("Program ended.");
        input.close();
    }
}