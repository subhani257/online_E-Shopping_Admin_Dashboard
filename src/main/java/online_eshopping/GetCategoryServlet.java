package online_eshopping;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/GetCategoryServlet")
public class GetCategoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handles GET requests
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Directly create the controller (no Singleton, no interface)
            CategoryController categoryController = new CategoryController();

            // Get all categories
            List<CategoryModel> categoryList = categoryController.getAllCategories();

            // Set as request attribute
            request.setAttribute("category", categoryList);

            // Forward to JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("insert.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Failed to load categories.");
            request.getRequestDispatcher("Error.jsp").forward(request, response);
        }
    }

    // POST just calls GET
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
