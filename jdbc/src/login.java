import java.sql.*;

public class login {
    public static void main(String[] args) throws SQLClientInfoException {
        Statement stmt =null;
        ResultSet rs=null;
        Connection conn=null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/web?serverTimezone=Asia/Shanghai";
            String user="root";
            String password="84916325";
            conn= DriverManager.getConnection(url,user,password);
            stmt=conn.createStatement();
            String sql="select*from tb_user";
            rs=stmt.executeQuery(sql);
            System.out.println("username\tpassword\t");
            while(rs.next()){

                String name=rs.getString("username");
                String psw=rs.getString("password");
                ;
                System.out.println("\t"+name+"\t"+password+"\t");
            }
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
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
