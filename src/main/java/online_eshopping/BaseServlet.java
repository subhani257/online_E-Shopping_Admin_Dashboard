package online_eshopping;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public abstract class BaseServlet extends HttpServlet {

    // Use Factory + Singleton pattern to obtain ProductService instance
    protected final ProdctInterface productService = ProductServiceFactory.getProductService();

    // Utility method to show alert and redirect
    protected void showAlertAndRedirect(HttpServletResponse response, String message, String location) throws IOException {
        response.getWriter().println(
            "<script>alert('" + message + "'); window.location.href = '" + location + "';</script>"
        );
    }

    // Abstract method for handling POST requests (implemented in subclasses)
    protected abstract void handlePost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException;

    // Abstract method for handling GET requests (implemented in subclasses)
    protected abstract void handleGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException;

    // Final doGet delegates to handleGet
    @Override
    protected final void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handleGet(request, response);
    }

    // Final doPost delegates to handlePost
    @Override
    protected final void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handlePost(request, response);
    }
}
