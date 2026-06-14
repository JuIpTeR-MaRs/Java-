import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "CarServlet",urlPatterns = "/CarServlet")
public class CarServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=utf-8");
        PrintWriter  out = resp.getWriter();
        List<Book> cart=null;
        boolean purflag=true;
        HttpSession session=req.getSession(false);
        if(session!=null){
        purflag=false;
        }else{
            cart=(List) session.getAttribute("cart");
            if(cart==null){
                purflag=false;
            }
        }
        if(!purflag){
            out.write("您还没购买任何书籍<br>");
        }else{
            out.write("您购买的书籍有：<br>");
            double price=0;
            for(Book book:cart){
            out.write(book.getName()+"<br>");
            }
        }
    }
}
