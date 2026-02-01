package online_eshopping;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@WebServlet("/GetAllServlet")
public class GetAllServlet extends BaseServlet {

    // Logger to log errors
    private static final Logger logger = Logger.getLogger(GetAllServlet.class.getName());

    // Implementing handleGet for the GET request
    @Override
    protected void handleGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Fetching the grouped products from the product service
            Map<String, List<ProductModel>> groupedProducts = productService.getProductsGroupedByCategory();

            // Debugging output
            if (groupedProducts == null) {
                logger.warning("groupedProducts is null");
            } else if (groupedProducts.isEmpty()) {
                logger.warning("groupedProducts is empty");
            } else {
                logger.info("groupedProducts retrieved with " + groupedProducts.size() + " categories.");
                for (Map.Entry<String, List<ProductModel>> entry : groupedProducts.entrySet()) {
                    logger.info("Category: " + entry.getKey() + " has " + entry.getValue().size() + " products.");
                }
            }

            // Set the grouped products in the request scope to display in the JSP
            request.setAttribute("groupedProducts", groupedProducts);

            // Forward to the JSP for rendering
            request.getRequestDispatcher("Display.jsp").forward(request, response);

        } catch (Exception e) {
            // Log the error and forward to an error page
            logger.severe("Error occurred while fetching grouped products: " + e.getMessage());
            request.setAttribute("errorMessage", "An error occurred while fetching products.");
            request.getRequestDispatcher("Error.jsp").forward(request, response);
        }
    }

    // Implementing handlePost for POST request (optional: reuse GET logic for POST)
    @Override
    protected void handlePost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Optional: Reuse GET logic for POST
        handleGet(request, response);
    }
}
