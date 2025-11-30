import java.util.Scanner;
public class Assignment3 {
void setArea(float r) {
System.out.println("The area of the circle is: " + (3.14 * r * r));
}
void setArea(double s) {
System.out.println("The area of the square is: " + (s * s));
}
void setArea(double[] hb) {
double h = hb[0];
double b = hb[1];
System.out.println("The area of the triangle is: " + (0.5 * b * h));
}
}
class Circle extends Assignment3 {
Scanner sc = new Scanner(System.in);
float getInputs() {
System.out.println("Please enter radius: ");
float r = sc.nextFloat(); // Missing line fixed
return r;
}
}
class Square extends Assignment3 {
Scanner sc = new Scanner(System.in);
double getInputs() {
System.out.println("Please enter length of side: ");
double s = sc.nextDouble();
return s;
}
}
class Triangle extends Assignment3 { // Capitalized to follow Java conventions
Scanner sc = new Scanner(System.in);
double[] getInputs() {
System.out.println("Please enter height: ");
double h = sc.nextDouble();
System.out.println("Please enter base: ");
double b = sc.nextDouble();
double[] arr = {h, b}; // Missing semicolon fixed
return arr;
}
}
class Tester2 {
public static void main(String[] args) {
Circle c = new Circle();
float r1 = c.getInputs();
c.setArea(r1);
Square s = new Square();
double s1 = s.getInputs();
s.setArea(s1);
Triangle t = new Triangle();
double[] hb1 = t.getInputs();
t.setArea(hb1);
}
}