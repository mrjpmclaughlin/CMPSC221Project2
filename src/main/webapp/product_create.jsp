<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Create Product</title>
</head>
<body>
<h1>Create New Product</h1>

<form action="${pageContext.request.contextPath}/products" method="post">
    <input type="hidden" name="action" value="create" />

    <label>ID:
        <input type="number" name="product_id" required />
    </label><br/><br/>

    <label>Name:
        <input type="text" name="product_name" required />
    </label><br/><br/>

    <label>Description:
        <input type="text" name="product_description" />
    </label><br/><br/>

    <label>Color:
        <input type="text" name="product_color" />
    </label><br/><br/>

    <label>Size:
        <input type="text" name="product_size" />
    </label><br/><br/>

    <label>Price:
        <input type="text" name="product_price" />
    </label><br/><br/>

    <input type="submit" value="Save Product" />
</form>

<p><a href="${pageContext.request.contextPath}/products">Back to Product List</a></p>

</body>
</html>
