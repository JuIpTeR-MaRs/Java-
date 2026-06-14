import java.sql.*;

public class Examples01 {
    public static void main(String[] args) throws SQLClientInfoException {
        Statement stmt =null;
        ResultSet rs=null;
        Connection conn=null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/jdbc?serverTimezone=Asia/Shanghai";

            String user="root";
            String password="84916325";
            conn= DriverManager.getConnection(url,user,password);
            stmt=conn.createStatement();
            String sql="select*from users";
            rs=stmt.executeQuery(sql);
            System.out.println("id\tname\tpassword\temail\tbirthday");
            while(rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                String psw=rs.getString("password");
                String email=rs.getString("email");
                Date birthday=rs.getDate("birthday");
                System.out.println(id+"\t"+name+"\t"+password+"\t"+email+"\t"+birthday);
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if(rs!=null){
                try{
                    rs.close();
                }catch (SQLException e){
                    e.printStackTrace();
                }
                rs=null;

            }
            if(stmt!=null){
                try{
                    stmt.close();
                }catch (SQLException e){
                    e.printStackTrace();
                }
                stmt=null;

            }
            if(conn!=null){
                try{
                    conn.close();
                }catch (SQLException e){
                    e.printStackTrace();
                }
            }
        }

    }
}
