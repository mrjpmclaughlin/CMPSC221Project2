<%@ page import="java.util.List" %>
<%@ page import="entity.Product" %>

<%
    // Require login (same as before)
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Product> products = (List<Product>) request.getAttribute("products");
    Product selectedProduct = (Product) request.getAttribute("selectedProduct");

    Double unitPriceAttr = (Double) request.getAttribute("unitPrice");
    Integer quantityAttr = (Integer) request.getAttribute("quantity");
    Double discountPercentAttr = (Double) request.getAttribute("discountPercent");
    Double discountAmountAttr = (Double) request.getAttribute("discountAmount");
    Double totalAttr = (Double) request.getAttribute("total");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Place Order</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        .order-container { max-width: 600px; margin: 0 auto; }
        .error { color: red; margin-top: 10px; }
        .result { margin-top: 20px; padding: 10px; border: 1px solid #ccc;
            border-radius: 4px; background: #f7f7f7; }
        form { margin-top: 15px; }
        select, input[type=number] { padding: 6px; margin: 5px 0; }
        button { padding: 8px 14px; }
        label { display: block; margin-top: 10px; }
    </style>
</head>
<body>

<h2>Place an Order</h2>

<div class="order-container">
    <p>Select a shoe from the product list and enter the quantity you want to buy.</p>
    <p>Quantity discounts: 5+ pairs = 5% off, 10+ pairs = 10% off.</p>

    <form action="sneaker" method="post">
        <label for="product_id">Product:</label>
        <select id="product_id" name="product_id" required>
            <option value="" disabled <%= (selectedProduct == null ? "selected" : "") %>>
                -- Select a product --
            </option>
            <%
                if (products != null) {
                    for (Product p : products) {
                        boolean isSelected = (selectedProduct != null &&
                                selectedProduct.getProduct_id() == p.getProduct_id());
            %>
            <option value="<%= p.getProduct_id() %>" <%= isSelected ? "selected" : "" %>>
                <%= p.getProduct_name() %> - $<%= p.getProduct_price() %>
            </option>
            <%
                    }
                }
            %>
        </select>

        <label for="quantity">Quantity:</label>
        <input type="number" id="quantity" name="quantity" min="1"
               value="<%= quantityAttr != null ? quantityAttr : 1 %>" required>

        <button type="submit">Calculate Total</button>
    </form>

    <% if (error != null) { %>
    <p class="error"><%= error %></p>
    <% } %>

    <% if (totalAttr != null && selectedProduct != null) { %>
    <div class="result">
        <p>Product: <strong><%= selectedProduct.getProduct_name() %></strong></p>
        <p>Unit price: $<%= String.format("%.2f", unitPriceAttr) %></p>
        <p>Quantity: <strong><%= quantityAttr %></strong></p>

        <% if (discountPercentAttr != null && discountPercentAttr > 0) { %>
        <p>Discount applied:
            <strong><%= (int)(discountPercentAttr * 100) %>%</strong>
        </p>
        <p>Discount amount:
            $<%= String.format("%.2f", discountAmountAttr) %>
        </p>
        <% } else { %>
        <p>No discount applied.</p>
        <% } %>

        <p>Total:
            <strong>$<%= String.format("%.2f", totalAttr) %></strong>
        </p>
    </div>
    <% } %>
</div>

<p><a href="index.jsp">Back to home</a></p>

</body>
</html>
