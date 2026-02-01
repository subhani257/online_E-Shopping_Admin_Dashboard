package online_eshopping;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/categories")
public class CategoryServlet extends HttpServlet {

    private CategoryService categoryService;

    @Override
    public void init() {
        categoryService = new CategoryService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String mode = request.getParameter("mode");
        if (mode == null) mode = "list";
        request.setAttribute("mode", mode);

        if ("edit".equals(mode) || "view".equals(mode)) {
            int id = Integer.parseInt(request.getParameter("id"));
            CategoryModel currentCategory = categoryService.getCategoryById(id);
            request.setAttribute("currentCategory", currentCategory);
        }

        List<CategoryModel> categories = categoryService.getAllCategories();
        request.setAttribute("categories", categories);

        request.getRequestDispatcher("ManageCategories.jsp").forward(request, response);
        
        
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String message;
        boolean isError = false;

        try {
            switch (action) {
                case "create":
                    CategoryModel newCategory = extractCategoryFromRequest(request);
                    if (categoryService.createCategory(newCategory)) {
                        message = "Category created successfully!";
                    } else {
                        message = "Failed to create category.";
                        isError = true;
                    }
                    break;

                case "update":
                    CategoryModel updatedCategory = extractCategoryFromRequest(request);
                    updatedCategory.setCategoryId(Integer.parseInt(request.getParameter("id")));
                    if (categoryService.updateCategory(updatedCategory)) {
                        message = "Category updated successfully!";
                    } else {
                        message = "Failed to update category.";
                        isError = true;
                    }
                    break;

                case "delete":
                    int deleteId = Integer.parseInt(request.getParameter("id"));
                    if (categoryService.deleteCategory(deleteId)) {
                        message = "Category deleted successfully!";
                    } else {
                        message = "Failed to delete category.";
                        isError = true;
                    }
                    break;

                default:
                    message = "Unknown action.";
                    isError = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            message = "An error occurred: " + e.getMessage();
            isError = true;
        }

        HttpSession session = request.getSession();
        if (isError) {
            session.setAttribute("error", message);
        } else {
            session.setAttribute("success", message);
        }

        response.sendRedirect(request.getContextPath() + "/categories");
    }

    private CategoryModel extractCategoryFromRequest(HttpServletRequest request) {
        CategoryModel category = new CategoryModel();
        category.setCategoryName(request.getParameter("categoryName"));
        category.setDescription(request.getParameter("description"));
        category.setGender(request.getParameter("gender"));
        category.setActive(Boolean.parseBoolean(request.getParameter("isActive")));
        return category;
    }
}
