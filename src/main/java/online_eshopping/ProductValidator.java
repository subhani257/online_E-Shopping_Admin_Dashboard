package online_eshopping;

public class ProductValidator {

    public static String validate(String name, String description, String priceStr, String stockStr,
                                  String size, String color, String categoryIdStr) {
        // Use constants for error messages
        if (name == null || name.trim().isEmpty()) return Constants.NAME_REQUIRED;
        if (description == null || description.trim().isEmpty()) return Constants.DESCRIPTION_REQUIRED;

        try {
            double price = Double.parseDouble(priceStr);
            if (price <= 0 || !priceStr.matches("^\\d+(\\.\\d{1,2})?$"))
                return Constants.PRICE_INVALID;
        } catch (NumberFormatException e) {
            return Constants.PRICE_MUST_BE_A_NUMBER; // Use the constant for this error message
        }

        try {
            int stock = Integer.parseInt(stockStr);
            if (stock < 0) return Constants.STOCK_INVALID;
        } catch (NumberFormatException e) {
            return Constants.STOCK_MUST_BE_A_VALID_NUMBER; // Use the constant for this error message
        }

        if (size == null || !size.matches("^(XS|S|M|L|XL|XXL|\\d+)$"))
            return Constants.SIZE_INVALID;

        if (color == null || color.trim().isEmpty()) return Constants.COLOR_REQUIRED;

        try {
            int categoryId = Integer.parseInt(categoryIdStr);
            if (categoryId <= 0) return Constants.CATEGORY_INVALID;
        } catch (NumberFormatException e) {
            return Constants.CATEGORY_ID_MUST_BE_A_VALID_NUMBER; // Use the constant for this error message
        }

        return null; // null means valid
    }
}
