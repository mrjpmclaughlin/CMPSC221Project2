<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Products</title>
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
    </tr>

    <c:forEach var="p" items="${products}">
        <tr>
            <td>${p.product_id}</td>
            <td>${p.product_name}</td>
            <td>${p.product_description}</td>
            <td>${p.product_color}</td>
            <td>${p.product_size}</td>
            <td>${p.product_price}</td>
        </tr>
    </c:forEach>
</table>

<hr/>

<h2>Add New Product</h2>
<form action="${pageContext.request.contextPath}/products" method="post">
    <label>ID: <input type="number" name="product_id" /></label><br/><br/>
    <label>Name: <input type="text" name="product_name" /></label><br/><br/>
    <label>Description: <input type="text" name="product_description" /></label><br/><br/>
    <label>Color: <input type="text" name="product_color" /></label><br/><br/>
    <label>Size: <input type="text" name="product_size" /></label><br/><br/>
    <label>Price: <input type="text" name="product_price" /></label><br/><br/>

    <input type="submit" value="Save Product" />
</form>

</body>
</html>