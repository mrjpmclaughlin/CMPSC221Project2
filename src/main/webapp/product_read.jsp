<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Products - Read</title>
</head>
<body>
<h1>Product List</h1>

<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Description</th>
        <th>Color</th>
        <th>Size</th>
        <th>Price</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="p" items="${products}">
        <tr>
            <td>${p.product_id}</td>
            <td>${p.product_name}</td>
            <td>${p.product_description}</td>
            <td>${p.product_color}</td>
            <td>${p.product_size}</td>
            <td>${p.product_price}</td>
            <td>
                <!-- Edit link goes to GET /products?action=edit&id=... -->
                <a href="${pageContext.request.contextPath}/products?action=edit&id=${p.product_id}">
                    Edit
                </a>

                &nbsp;|&nbsp;

                <!-- Delete uses POST /products with action=delete -->
                <form action="${pageContext.request.contextPath}/products"
                      method="post"
                      style="display:inline;">
                    <input type="hidden" name="action" value="delete" />
                    <input type="hidden" name="product_id" value="${p.product_id}" />
                    <input type="submit" value="Delete"
                           onclick="return confirm('Are you sure you want to delete this product?');" />
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<hr/>

<p>
    <a href="${pageContext.request.contextPath}/products?action=create">
        Add New Product
    </a>
</p>

<p><a href="index.jsp">Back to Home</a></p>

</body>
</html>
