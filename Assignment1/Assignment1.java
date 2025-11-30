package Assignment1;
public class Assignment1 {
private String name;
private String branch;
private String registrationId;
private long ContactNumber;
private static int counter;
static
{
counter=1001;
}
public Assignment1(String name, long ContactNumber,
String branch)
{
this.name=name;
this.branch= branch;
this.ContactNumber=ContactNumber;
this.registrationId="D"+ counter;
Assignment1.counter++;

}
public String getName() {
return name;
}
public void setName(String name) {
this.name = name;
}
public String getBranch() {
return branch;
}
public void setBranch(String branch) {
this.branch = branch;
}
public long getContactNumber() {
return ContactNumber;
}
public void setContactNumber(long contactNumber)
{

ContactNumber = contactNumber;
}
public static int getCounter() {
return counter;
}
public static void setCounter(int counter) {
Assignment1.counter = counter;
}
public String getRegistrationId() {
return registrationId;
}
public static void main(String[] args)
{

Assignment1 student1 = new Assignment1("Rohit",

1234567889, "Computer" );

Assignment1 student2 = new Assignment1("Sayli",

1988612300, "Mechanical");

System.out.println("Hi "
+student1.getName()+"! Your registration id is "+
student1.getRegistrationId());
System.out.println("Hi "
+student2.getName()+"! Your registration id is "+
student2.getRegistrationId());
}
}