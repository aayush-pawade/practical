//package Practical1;

public class Melange {
    private String name;
    private String branch;
    private String RId;
    private long CNo;
    private static int counter;

static{
    counter = 1001;
}
public Melange(String name,long CNo, String branch){
    this.name = name;
    this.branch = branch;
    this.CNo = CNo;
    this.RId = "D" + counter;
    Melange.counter++;
}
public String getName(){
    return name;
}
public void setName(String name){
    this.name = name ;
}
///////////
public String getBranch(){
    return branch;
}
public void setBranch(String branch){
    this.branch = branch ;
}
///////////
public long getCNo(){
    return CNo;
}
public void setCNo(long CNo){
    this.CNo = CNo ;
}
//////////
public static int getCounter(){
    return counter;
}
public static void setCounter(int counter){
    Melange.counter = counter;
}
/////////
public String getRId(){
    return RId;
}


public static void main (String[] args){
    Melange student1 = new Melange("Rohit",123456789, "Computer");
    Melange student2 = new Melange("Amay",123456989, "Data Science");

    System.out.println("Hi "+student1.getName()+"! Your registration Id is "+student1.getRId());
    System.out.println("Hi "+student2.getName()+"! Your registration Id is "+student2.getRId());

}
}
