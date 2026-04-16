import java.sql.*;

public class JDBCDemo {
    public static void main(String[] args) throws Exception {

        /*
         import package
         load and register
         create connection
         create statement
         execute statement
         process the results
         close connection
         */

        String url = "jdbc:postgresql://localhost:5432/demodb";
        String uname = "postgres";
        String password = "admin";


//        Class.forName("org.postgresql.Driver");
        Connection conn = DriverManager.getConnection(url,  uname, password);
        System.out.println("Connection Established");
        // create statement
//        Statement st = conn.createStatement();


        // READ
//        String query = "select name, age from student where id = 1 ";
//        String selectSQl = "select * from student";
//        ResultSet rs = st.executeQuery(selectSQl);
//        if (rs.next()){
//            System.out.println(rs.getString("name"));
//            System.out.println(rs.getString("age"));
//        }

//        while (rs.next()){
//            System.out.print(rs.getInt(1) + " - ");
//            System.out.print(rs.getString(2) + " - ");
//            System.out.println(rs.getInt(3));
//        }

//        INSERT
//        String insertSql = "insert into student values (8,'a8', 40)";
//        boolean status = st.execute(insertSql);  // false while insert/update/delete
//        System.out.println("insert status: " + status);

//        UPDATE
//        String updateSql = "update student set name='Test' where id=7";
//        boolean status = st.execute(updateSql);  // false while insert/update/delete
//        System.out.println("update status: " + status);

        // DELETE
//        String deleteSql = "delete from student where id=1 and name='a1'";
//        boolean status = st.execute(deleteSql);  // false while insert/update/delete
//        System.out.println("delete status: " + status);


        // prepare statement
        int id = 20;
        String name = "test02";
        int age = 50;

        String insertQuery = "insert into student values (?,?,?)";
        PreparedStatement pst = conn.prepareStatement(insertQuery);
        pst.setInt(1, id);
        pst.setString(2, name);
        pst.setInt(3, age);

        pst.execute();


        conn.close();
        System.out.println("Connection Closed");
    }
}