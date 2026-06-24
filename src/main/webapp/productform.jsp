<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Product</title>
    
</head>
<body>
<div class="container">
    <h2>Add New Product</h2>

    <%
        String error = (String) request.getAttribute("error");
        String success = (String) request.getAttribute("success");

        Object nameObj = request.getAttribute("name");
        Object priceObj = request.getAttribute("price");
        Object quantityObj = request.getAttribute("quantity");
        Object categoryObj = request.getAttribute("category");

        String name = nameObj != null ? nameObj.toString() : "";
        String price = priceObj != null ? priceObj.toString() : "";
        String quantity = quantityObj != null ? quantityObj.toString() : "";
        String category = categoryObj != null ? categoryObj.toString() : "";
    %>

    <% if (error != null) { %>
        <div class="error"><%= error %></div>
    <% } %>

    <% if (success != null) { %>
        <div class="success"><%= success %></div>
    <% } %>

    <form action="<%= request.getContextPath() %>/AddProductServlet" method="post">
        <label>Product Name</label>
        <input type="text" name="name" value="<%= name %>" required><br><br>

        <label>Price</label>
        <input type="number" name="price" step="0.01" min="0.01" value="<%= price %>" required><br><br>

        <label>Quantity</label>
        <input type="number" name="quantity" min="0" value="<%= quantity %>" required><br><br>

        <label>Category</label>
        <input type="text" name="category" value="<%= category %>" required><br><br>

        <button type="submit" class="btn">Save Product</button>
    </form>
</div>
</body>
</html>