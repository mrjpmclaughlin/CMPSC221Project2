package com.example;

import entity.Product;
import entity.ProductDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private final ProductDAO productDAO = new ProductDAO();


      //user has to login as admin
    private boolean requireLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!requireLogin(request, response)) {
            return;
        }

        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            action = "read";
        }

        switch (action) {
            case "create":
                // Show empty create form
                forward(request, response, "/product_create.jsp");
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                showDeleteConfirm(request, response);
                break;
            case "read":
            default:
                listProducts(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!requireLogin(request, response)) {
            return;
        }

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            action = "create";
        }

        switch (action) {
            case "update":
                updateProduct(request, response);
                break;
            case "delete":
                deleteProduct(request, response);
                break;
            case "create":
            default:
                createProduct(request, response);
                break;
        }
    }

    //helpers

    //handles the read actions
    private void listProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Product> products = productDAO.getAll();
        request.setAttribute("products", products);
        forward(request, response, "/product_read.jsp");
    }

    //handles the edit action
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        int id = Integer.parseInt(idStr);
        Optional<Product> productOpt = productDAO.get(id);

        if (productOpt.isEmpty()) {
            // If the product doesnt exixt go back to the list
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        request.setAttribute("product", productOpt.get());
        forward(request, response, "/product_update.jsp");
    }

    //handles the delete action
    private void showDeleteConfirm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        int id = Integer.parseInt(idStr);
        Optional<Product> productOpt = productDAO.get(id);

        if (productOpt.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        request.setAttribute("product", productOpt.get());
        forward(request, response, "/product_delete.jsp");
    }

    //create a product to put in the list
    private void createProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String idStr   = request.getParameter("product_id");
        String name    = request.getParameter("product_name");
        String desc    = request.getParameter("product_description");
        String color   = request.getParameter("product_color");
        String size    = request.getParameter("product_size");
        String price   = request.getParameter("product_price");

        if (idStr != null && !idStr.isBlank() &&
                name != null && !name.isBlank()) {

            int id = Integer.parseInt(idStr);

            Product p = new Product(id, name, desc, color, size, price);
            productDAO.insert(p);
        }

        // go back to list
        response.sendRedirect(request.getContextPath() + "/products");
    }

    //update a product from the products list
    private void updateProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String idStr   = request.getParameter("product_id");
        String name    = request.getParameter("product_name");
        String desc    = request.getParameter("product_description");
        String color   = request.getParameter("product_color");
        String size    = request.getParameter("product_size");
        String price   = request.getParameter("product_price");

        if (idStr != null && !idStr.isBlank()) {
            int id = Integer.parseInt(idStr);

            Product p = new Product(id, name, desc, color, size, price);
            productDAO.update(p);
        }

        response.sendRedirect(request.getContextPath() + "/products");
    }

    //delete a product from the list
    private void deleteProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String idStr = request.getParameter("product_id");
        if (idStr != null && !idStr.isBlank()) {
            int id = Integer.parseInt(idStr);

            // Use DAO to build a Product, then delete
            productDAO.get(id).ifPresent(productDAO::delete);
        }

        response.sendRedirect(request.getContextPath() + "/products");
    }

    private void forward(HttpServletRequest request,
                         HttpServletResponse response,
                         String path) throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher(path);
        rd.forward(request, response);
    }
}
