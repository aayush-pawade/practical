import java.util.Scanner;
class Adder {
// Data members
private int[] arr; // 1D array of distinct integers
private int targetSum; // target sum
// Constructor
public Adder() {
// Initialize with empty defaults
arr = new int[0];
targetSum = 0;
}
// Function to get data from user
public void getdata() {
Scanner sc = new Scanner(System.in);
System.out.print("Enter number of elements in array: ");
int n = sc.nextInt();
arr = new int[n];
System.out.println("Enter " + n + " distinct integers:");
for (int i = 0; i < n; i++) {
arr[i] = sc.nextInt();
}
System.out.print("Enter target sum: ");
targetSum = sc.nextInt();
}
// Function to find and return two numbers that sum up to targetSum
public int[] numsum() {
for (int i = 0; i < arr.length; i++) {
for (int j = i + 1; j < arr.length; j++) {
if (arr[i] + arr[j] == targetSum) {
return new int[]{arr[i], arr[j]};
}
}
}
// No pair found
return new int[0];
}
}
public class Assignment2 {
public static void main(String[] args) {
Adder adder = new Adder();
// Input array and target
adder.getdata();
// Get result
int[] result = adder.numsum();
// Display output
if (result.length == 0) {
System.out.println("No two numbers sum up to the target value.");
} else {
System.out.println("The two numbers that sum up to target are: " + result[0] + " and ");
}
}
}