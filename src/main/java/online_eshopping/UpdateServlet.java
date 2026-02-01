package online_eshopping;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/UpdateServlet")
@MultipartConfig
public class UpdateServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;

    // Use singleton pattern for CategoryInterface
 // Use direct instance of CategoryController
    private final CategoryController categoryService = new CategoryController();


    // Handle GET request to show the update form
    @Override
    protected void handleGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String pidParam = request.getParameter("productid");

            if (pidParam == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing product ID");
                return;
            }

            int productid = Integer.parseInt(pidParam);

            // Fetch product details using ProductInterface (assumed in BaseServlet)
            List<ProductModel> productList = productService.getById(productid);
            if (productList.isEmpty()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Product not found");
                return;
            }

            ProductModel product = productList.get(0);

            // Use CategoryInterface instead of static method
            List<CategoryModel> category = categoryService.getAllCategories();

            request.setAttribute("product", product);
            request.setAttribute("category", category);

            RequestDispatcher dispatcher = request.getRequestDispatcher("Update.jsp");
            dispatcher.forward(request, response);
        } catch (NumberFormatException e) {
            // Handle invalid format for product ID
            e.printStackTrace();
            request.setAttribute("errorMessage", "Invalid product ID format.");
            request.getRequestDispatcher("/Error.jsp").forward(request, response);
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred while processing your request.");
            request.getRequestDispatcher("/Error.jsp").forward(request, response);
        }
    }

    // Handle POST request to update the product
    @Override
    protected void handlePost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Get form parameters
            int productid = Integer.parseInt(request.getParameter("productid"));
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String stockStr = request.getParameter("stock_quantity");
            String size = request.getParameter("size");
            String color = request.getParameter("color");
            String categoryIdStr = request.getParameter("category_id");

            // Validate the form data using the ProductValidator
            String validationError = ProductValidator.validate(name, description, priceStr, stockStr, size, color, categoryIdStr);

            if (validationError != null) {
                // If validation fails, return the error and forward back to the form with the error message
                request.setAttribute("errorMessage", validationError);
                request.setAttribute("product", new ProductModel(productid, name, description, 
                    Double.parseDouble(priceStr), Integer.parseInt(stockStr), size, color, Integer.parseInt(categoryIdStr), request.getParameter("existing_image_url")));
                List<CategoryModel> category = categoryService.getAllCategories();
                request.setAttribute("category", category);
                request.getRequestDispatcher("Update.jsp").forward(request, response);
                return;
            }

            // Parse validated values
            double price = Double.parseDouble(priceStr);
            int stock_quantity = Integer.parseInt(stockStr);
            int category_id = Integer.parseInt(categoryIdStr);

            String image_url;

            // Handle file upload
            Part filePart = request.getPart("image_url");
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                filePart.write(uploadPath + File.separator + fileName);
                image_url = "uploads/" + fileName;
            } else {
                image_url = request.getParameter("existing_image_url");
            }

            // Update the product
            boolean ok = productService.updatedata(
                productid, name, description, price,
                stock_quantity, size, color, category_id, image_url
            );

            if (ok) {
                showAlertAndRedirect(response, "Product updated successfully.", "GetAllServlet");
            } else {
                request.getRequestDispatcher("/wrong.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            // Handle invalid number formats for price, stock, or category ID
            e.printStackTrace();
            request.setAttribute("errorMessage", "Invalid data format in fields.");
            request.getRequestDispatcher("/Error.jsp").forward(request, response);
        } catch (IOException | ServletException e) {
            // Handle issues with file upload or other IO problems
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error uploading the file or processing the data.");
            request.getRequestDispatcher("/Error.jsp").forward(request, response);
        } catch (Exception e) {
            // Catch any other unexpected exceptions
            e.printStackTrace();
            request.setAttribute("errorMessage", "An unexpected error occurred.");
            request.getRequestDispatcher("/Error.jsp").forward(request, response);
        }
    }
}
