<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Menu" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Foodzy | Restaurant Menu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/restaurant.css">
</head>
<body>

<%@ include file="include/navbar.jsp" %>

<main class="page">
    <div class="page-heading">
        <div>
            <a href="restaurant" style="color: #b6ff3b; text-decoration: none; font-size: 13px; font-weight: 600; display: inline-block; margin-bottom: 12px;">← Back to restaurants</a>
            <h1>Menu Items</h1>
            <p style="color: #a1a1aa; font-size: 14px; margin-top: 4px;">Choose from our freshly prepared dishes below.</p>
        </div>
    </div>

<%
    List<Menu> menuList = (List<Menu>) request.getAttribute("menuList");
    if (menuList != null && !menuList.isEmpty()) {
%>
    <div class="menu-grid">
<% for (Menu menu : menuList) { %>
        <article class="food-card">
            <div class="food-image">
                <img src="<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>">
                <div class="status-badge status-open">Available</div>
            </div>
            <div class="food-content">
                <h3 class="food-name"><%= menu.getItemName() %></h3>
                <p class="food-description"><%= menu.getDescription() != null ? menu.getDescription() : "Freshly prepared delicious item." %></p>
                <div style="display: flex; align-items: center; justify-content: space-between; margin-top: 16px;">
                    <span style="font-size: 18px; font-weight: 800; color: #ffffff;">&#8377;<%= String.format("%.2f", menu.getPrice()) %></span>
                    <a href="cart?action=add&menuId=<%= menu.getMenuId() %>" class="add-button" style="width: auto; padding: 0 20px;">+ Add</a>
                </div>
            </div>
        </article>
<% } %>
    </div>
<% } else { %>
    <div class="restaurant-card" style="padding: 60px; text-align: center;">
        <h2 style="font-size: 22px; color: #ffffff; margin-bottom: 8px;">No menu items found</h2>
        <p style="color: #a1a1aa; font-size: 14px; margin-bottom: 20px;">This restaurant has no active menu items right now.</p>
        <a href="restaurant" class="menu-button" style="max-width: 200px; margin: 0 auto; display: inline-flex;">Back to restaurants</a>
    </div>
<% } %>
</main>

<%@ include file="include/footer.jsp" %>

</body>
</html>