import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;
import org.apache.commons.dbcp2.BasicDataSource;

public class Main {
    public static DataSource ds = null;

    static {
        BasicDataSource bds = new BasicDataSource();
        bds.setDriverClassName("com.mysql.cj.jdbc.Driver"); // 建议使用新驱动类名
        bds.setUrl("jdbc:mysql://localhost:3306/jdbc?serverTimezone=Asia/Shanghai");
        bds.setUsername("root");
        bds.setPassword("84916325");
        bds.setInitialSize(5);
        ds = bds;
    }

    public static void main(String[] args) throws SQLException {
        Connection con = ds.getConnection();
        DatabaseMetaData metaData = con.getMetaData();

        // 正确输出数据库元信息
        System.out.println("数据库URL: " + metaData.getURL());
        System.out.println("用户名: " + metaData.getUserName());

        // 注意：无法直接从Connection获取密码，但可以打印连接池配置（仅用于调试）
        System.out.println("密码: ********"); // 密码不建议明文输出

        con.close();
    }
}
