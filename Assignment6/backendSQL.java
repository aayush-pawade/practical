import java.sql.*;
class myException extends Exception {
public myException(String e) {
super(e);
}
}
class backendSQL {
public void database(String username, int password, long contactNo, String gender, String qualification) {
    try {
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentDB", "root", "135v290v#@Onk");
Statement stmt = con.createStatement();
stmt.executeUpdate(
"insert into student VALUES"+ "(" + '"' + username +
'"' + ',' + password
                    + ','
                    + contactNo + '"'+ '"' + gender + '"' + ',' +
'"'
                    + qualification + '"'
                    + ");");
    ResultSet rs = stmt.executeQuery("select * from student");
    while (rs.next())
System.out.println(rs.getString(1) + " " + rs.getInt(2) + " " + rs.getInt(3) + " " + rs.getString(4) + " " + rs.getString(5));
    con.close();
  } catch (SQLException | ClassNotFoundException e) {
     System.out.println(e);
}
}
}