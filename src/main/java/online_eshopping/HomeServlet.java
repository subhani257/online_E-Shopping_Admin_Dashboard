package online_eshopping;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;


public class HomeServlet extends HttpServlet {

    private CategoryService categoryService;

    @Override
    public void init() {
        categoryService = new CategoryService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<CategoryModel> categories = categoryService.getAllCategories();
        request.setAttribute("categories", categories);

        request.getRequestDispatcher("Home.jsp").forward(request, response);
        
        System.out.println("Categories size: " + categories.size());
        for (CategoryModel c : categories) {
            System.out.println(c.getCategoryName());
        }

    }
}
