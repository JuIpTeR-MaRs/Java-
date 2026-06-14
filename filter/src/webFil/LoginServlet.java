package webFil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name="LoginServlet",urlPatterns = "/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username"); // 获得用户名
        String password = req.getParameter("password"); // 获得密码
        if ("itcast".equals(username) && "123456".equals(password)) {// 检查用户名和密码
            // 登录成功，将用户状态 user 对象存入 session域
            User user = new User();	user.setUsername(username);
            user.setPassword(password);
            req.getSession().setAttribute("user", user);
            String autoLogin = req.getParameter("autologin"); // 发送自动登录的cookie
            if (autoLogin != null)
            {// 注意 cookie 中的密码要加密
                Cookie cookie = new Cookie("autologin", username + "-"+ password);
                cookie.setMaxAge(Integer.parseInt(autoLogin));
                cookie.setPath(req.getContextPath());
                resp.addCookie(cookie);
            }
            resp.sendRedirect(req.getContextPath()+"/home.jsp");// 跳转至首页
        }
        else {
            req.setAttribute("errerMsg", "用户名或密码错误");
            req.getRequestDispatcher("/login.jsp").forward(req,resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
