package online_eshopping;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/InsertServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, // 1MB
                 maxFileSize = 1024 * 1024 * 5,   // 5MB
                 maxRequestSize = 1024 * 1024 * 10) // 10MB
public class InsertServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "uploads";

    // Handle GET request - show the insert form
    @Override
    protected void handleGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to the insert form JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("InsertForm.jsp");
        dispatcher.forward(request, response);
    }

    // Handle POST request - insert a new product
 // Handle POST request - insert a new product
    @Override
    protected void handlePost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String stockStr = request.getParameter("stock_quantity");
            String size = request.getParameter("size");
            String color = request.getParameter("color");
            String categoryIdStr = request.getParameter("category_id");

            // Server-side validation
            String validationError = ProductValidator.validate(name, description, priceStr, stockStr, size, color, categoryIdStr);
            if (validationError != null) {
                request.setAttribute("errorMessage", validationError);
                request.getRequestDispatcher("Insert.jsp").forward(request, response);
                return;
            }

            // Convert numeric values after validation
            double price = Double.parseDouble(priceStr);
            int stock_quantity = Integer.parseInt(stockStr);
            int category_id = Integer.parseInt(categoryIdStr);

            // Handle image upload
            Part filePart = request.getPart("image_url");
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            filePart.write(uploadPath + File.separator + fileName);
            String image_url = UPLOAD_DIR + "/" + fileName;

            // Insert data
            boolean isSuccess = productService.insertData(
                name, description, price, stock_quantity, size, color, category_id, image_url
            );

            if (isSuccess) {
                showAlertAndRedirect(response, "Data insert successful", "GetAllServlet");
            } else {
                request.setAttribute("errorMessage", "Failed to insert data. Please try again.");
                request.getRequestDispatcher("wrong.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An unexpected error occurred.");
            request.getRequestDispatcher("Error.jsp").forward(request, response);
        }
    }

    
}
