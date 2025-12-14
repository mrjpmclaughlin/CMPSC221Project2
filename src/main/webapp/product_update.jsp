<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Update Product</title>
</head>
<body>
<h1>Update Product</h1>

<c:if test="${product == null}">
    <p>No product found.</p>
    <p><a href="${pageContext.request.contextPath}/products">Back to Product List</a></p>
</c:if>

<c:if test="${product != null}">
    <form action="${pageContext.request.contextPath}/products" method="post">
        <input type="hidden" name="action" value="update" />

        <label>ID (read-only):
            <input type="number" name="product_id" value="${product.product_id}" readonly />
        </label><br/><br/>

        <label>Name:
            <input type="text" name="product_name" value="${product.product_name}" required />
        </label><br/><br/>

        <label>Description:
            <input type="text" name="product_description" value="${product.product_description}" />
        </label><br/><br/>

        <label>Color:
            <input type="text" name="product_color" value="${product.product_color}" />
        </label><br/><br/>

        <label>Size:
            <input type="text" name="product_size" value="${product.product_size}" />
        </label><br/><br/>

        <label>Price:
            <input type="text" name="product_price" value="${product.product_price}" />
        </label><br/><br/>

        <input type="submit" value="Update Product" />
    </form>
</c:if>

<p><a href="${pageContext.request.contextPath}/products">Back to Product List</a></p>

</body>
</html>
