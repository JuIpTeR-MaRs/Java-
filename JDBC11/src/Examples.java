import org.apache.commons.dbcp2.BasicDataSourceFactory;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Examples {
    public static DataSource ds=null;
    static{
        Properties pro = new Properties();
        try{
            InputStream in=new Examples().getClass().getClassLoader().getResourceAsStream("jdbc.properties");
            pro.load(in);
            ds= BasicDataSourceFactory.createDataSource(pro);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
