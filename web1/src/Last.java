import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "Last", urlPatterns = "/Last")
public class Last extends HttpServlet { // 1. 添加public修饰符
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=utf-8");
		Cookie[] cookies = request.getCookies();
		boolean foundLastTime = false;

		if (cookies != null && cookies.length > 0) {
			for (Cookie cookie : cookies) {
				if ("lastTime".equals(cookie.getName())) {
					foundLastTime = true;
					String decodedValue = URLDecoder.decode(cookie.getValue(), "utf-8");
					response.getWriter().write("欢迎回来，您上次访问时间为:" + decodedValue);

					// 更新cookie值
					Date now = new Date();
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
					String encodedTime = URLEncoder.encode(sdf.format(now), "utf-8");
					cookie.setValue(encodedTime);
					cookie.setMaxAge(60 * 60 * 24 * 30);
					response.addCookie(cookie);
					break;
				}
			}
		}

		if (!foundLastTime) {
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
			String encodedTime = URLEncoder.encode(sdf.format(now), "utf-8");
			Cookie newCookie = new Cookie("lastTime", encodedTime);
			newCookie.setMaxAge(60 * 60 * 24 * 30);
			response.addCookie(newCookie);
			response.getWriter().write("您好，欢迎您首次访问");
		}
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		this.doGet(request, response); // 2. 修复递归调用问题
	}
}