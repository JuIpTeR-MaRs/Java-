package webFil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;
import java.io.PrintWriter;

@WebFilter(filterName="MyFilter02",urlPatterns = "/MyServlet")
public class MyFilter02 implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        PrintWriter out = response.getWriter();
        out.println("MyFilter02before");
        chain.doFilter(request, response);
        out.println("MyFilter02after");
    }

    @Override
    public void destroy() {

    }
}
