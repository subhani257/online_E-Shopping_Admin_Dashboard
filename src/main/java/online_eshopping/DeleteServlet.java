package online_eshopping;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.logging.Logger;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;

    // Logger to log errors
    private static final Logger logger = Logger.getLogger(DeleteServlet.class.getName());

    // Handle GET request for deleting the product
    @Override
    protected void handleGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Retrieve the product ID from the request parameter
            String productIdParam = request.getParameter("productid");
            if (productIdParam == null || productIdParam.isEmpty()) {
                throw new IllegalArgumentException("Product ID is required");
            }

            int productId = Integer.parseInt(productIdParam);

            // Call productService to delete the product
            boolean isDeleted = productService.deletedata(productId);

            if (isDeleted) {
                showAlertAndRedirect(response, "Product deleted successfully.", "GetAllServlet");
            } else {
                showAlertAndRedirect(response, "Failed to delete product. Please try again.", "GetAllServlet");
            }

        } catch (NumberFormatException e) {
            // Log the error and forward to error page with a user-friendly message
            logger.warning("Invalid product ID: " + e.getMessage());
            showAlertAndRedirect(response, "Invalid product ID. Please check the ID and try again.", "GetAllServlet");
        } catch (IllegalArgumentException  e) {
            // Log the error and forward to error page
            logger.severe("Error parsing product ID: " + e.getMessage());
            showAlertAndRedirect(response, "Product ID must be a valid number.", "GetAllServlet");
        } catch (Exception e) {
            // Log any other unexpected errors
            logger.severe("Error occurred while deleting product: " + e.getMessage());
            showAlertAndRedirect(response, "An unexpected error occurred. Please try again later.", "GetAllServlet");
        }
    }

    // Handle POST request - delegates to handleGet as deletion is handled by GET
    @Override
    protected void handlePost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Call handleGet since deleting is handled by GET request
        handleGet(request, response);
    }
}
