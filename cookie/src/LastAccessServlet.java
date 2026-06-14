import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet(name = "LastAccessServlet",urlPatterns = "/LastAccessServlet")
public class LastAccessServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException,IOException {
        response.setContentType("text/html;charset=utf-8");
        Cookie[] cookies=request.getCookies();
        boolean flag=false;
        if(cookies.length >0&&cookies!=null){
            for(Cookie cookie:cookies) {
                String name=cookie.getName();
                if("lastTime".equals(name)){
                    flag=true;
                    String value=cookie.getValue();
                    System.out.println("解码前："+value);
                    value= URLDecoder.decode(value, "utf-8");
                    System.out.println("解码后："+value);
                    response.getWriter().write("欢迎回来，您上次访问时间为:"+value);
                    Date date=new Date();
                    SimpleDateFormat timesdf=new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
                    String str_time=timesdf.format(date);
                    System.out.println("编码前："+str_time);
                    str_time=URLEncoder.encode(str_time, "utf-8");
                    System.out.println("编码后："+str_time);
                    cookie.setValue(str_time);
                    cookie.setMaxAge(60*60*24*30);
                    response.addCookie(cookie);
                    break;
                }
            }
            if(cookies==null || cookies.length==0 || flag==false){
                Date date=new Date();
                SimpleDateFormat sdf=new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
                String str_date=sdf.format(date);
                System.out.println("编码前："+str_date);
                str_date= URLEncoder.encode(str_date,"utf-8");
                System.out.println("编码后："+str_date);
                Cookie cookie=new Cookie("lastTime",str_date);
                cookie.setMaxAge(60*60*24*30);
                response.addCookie(cookie);
                response.getWriter().write("您好，欢迎您首次访问");
            }
        }
    }
    public void doPost(HttpServletRequest request,HttpServletResponse
            response)throws ServletException,IOException{
        this.doPost(request,response);
    }
}
