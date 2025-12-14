<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Delete Product</title>
</head>
<body>
<h1>Delete Product</h1>

<c:if test="${product == null}">
    <p>No product found.</p>
    <p><a href="${pageContext.request.contextPath}/products">Back to Product List</a></p>
</c:if>

<c:if test="${product != null}">
    <p>Are you sure you want to delete this product?</p>

    <ul>
        <li>ID: ${product.product_id}</li>
        <li>Name: ${product.product_name}</li>
        <li>Description: ${product.product_description}</li>
        <li>Color: ${product.product_color}</li>
        <li>Size: ${product.product_size}</li>
        <li>Price: ${product.product_price}</li>
    </ul>

    <form action="${pageContext.request.contextPath}/products" method="post">
        <input type="hidden" name="action" value="delete" />
        <input type="hidden" name="product_id" value="${product.product_id}" />
        <input type="submit" value="Yes, delete it" />
    </form>

    <p><a href="${pageContext.request.contextPath}/products">Cancel</a></p>
</c:if>

</body>
</html>
