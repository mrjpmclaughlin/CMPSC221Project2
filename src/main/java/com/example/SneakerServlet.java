package com.example;

import entity.Product;
import entity.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@WebServlet("/sneaker")  // the "order" page
public class SneakerServlet extends HttpServlet {

    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Load all products for the dropdown
        List<Product> products = productDAO.getAll();
        req.setAttribute("products", products);

        // Show the order page
        req.getRequestDispatcher("/sneaker.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Always reload the product list so the dropdown is populated
        List<Product> products = productDAO.getAll();
        req.setAttribute("products", products);

        String productIdParam = req.getParameter("product_id");
        String quantityParam = req.getParameter("quantity");

        if (productIdParam == null || productIdParam.isBlank()) {
            req.setAttribute("error", "Please select a product.");
            req.getRequestDispatcher("/sneaker.jsp").forward(req, resp);
            return;
        }

        int productId;
        try {
            productId = Integer.parseInt(productIdParam);
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Invalid product selected.");
            req.getRequestDispatcher("/sneaker.jsp").forward(req, resp);
            return;
        }

        // Fetch the selected product
        Optional<Product> productOpt = productDAO.get(productId);
        if (productOpt.isEmpty()) {
            req.setAttribute("error", "Selected product not found.");
            req.getRequestDispatcher("/sneaker.jsp").forward(req, resp);
            return;
        }
        Product selectedProduct = productOpt.get();
        req.setAttribute("selectedProduct", selectedProduct);

        int quantity;
        try {
            quantity = Integer.parseInt(quantityParam);
            if (quantity <= 0) {
                throw new NumberFormatException("Non-positive quantity");
            }
        } catch (NumberFormatException ex) {
            req.setAttribute("error", "Please enter a valid quantity.");
            req.getRequestDispatcher("/sneaker.jsp").forward(req, resp);
            return;
        }

        // Parse price from product (stored as String)
        double unitPrice;
        try {
            unitPrice = Double.parseDouble(selectedProduct.getProduct_price());
        } catch (NumberFormatException ex) {
            req.setAttribute("error", "Invalid price format for selected product.");
            req.getRequestDispatcher("/sneaker.jsp").forward(req, resp);
            return;
        }

        // discounts for bulk buying
        double discountPercent = 0.0;
        if (quantity >= 10) {
            discountPercent = 0.10;
        } else if (quantity >= 5) {
            discountPercent = 0.05;
        }

        double subtotal = unitPrice * quantity;
        double discountAmount = subtotal * discountPercent;
        double total = subtotal - discountAmount;

        req.setAttribute("unitPrice", unitPrice);
        req.setAttribute("quantity", quantity);
        req.setAttribute("discountPercent", discountPercent);
        req.setAttribute("discountAmount", discountAmount);
        req.setAttribute("total", total);

        // Back to JSP to show result
        req.getRequestDispatcher("/sneaker.jsp").forward(req, resp);
    }
}
