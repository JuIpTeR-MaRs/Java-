import java.sql.*;

public class Examples03 {
    public static void main(String[] args) throws SQLClientInfoException {
        Statement stmt =null;
        PreparedStatement stamt=null;
        ResultSet rs=null;
        Connection conn=null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/jdbc?serverTimezone=Asia/Shanghai";

            String user="root";
            String password="84916325";
            conn= DriverManager.getConnection(url,user,password);
            stmt=conn.createStatement();
            //查询
            String sql="select*from users";
            stmt=conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
            rs= stmt.executeQuery(sql);
            System.out.print("第三条数据值");
            rs.absolute(3);
            System.out.println(rs.getString("name"));
            rs.beforeFirst();
            rs.next();
            System.out.println(rs.getString("name"));
            //插入
            String sql1="insert into users(name,password,email,birthday) values(?,?,?,?)";
            PreparedStatement statement=conn.prepareStatement(sql1);
            statement.setString(1,"zhangsan");
            statement.setString(2,"123456");
            statement.setString(3,"123456@qq.com");
            statement.setDate(4, Date.valueOf("2023-03-25"));
            statement.executeUpdate();
            stamt=conn.prepareStatement(sql);
            rs=stmt.executeQuery(sql);
//            System.out.println("id\tname\tpassword\temail\tbirthday");
//            while(rs.next()){
//                int id=rs.getInt("id");
//                String name=rs.getString("name");
//                String psw=rs.getString("password");
//                String email=rs.getString("email");
//                Date birthday=rs.getDate("birthday");
//                System.out.println(id+"\t"+name+"\t"+password+"\t"+email+"\t"+birthday);
//            }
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
