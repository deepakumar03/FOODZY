<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Restaurant" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Foodzy | Discover Restaurants</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/restaurant.css">
</head>
<body>

<%@ include file="include/navbar.jsp" %>

<section class="hero">
    <div class="hero-content">
        <div class="hero-label">Salem food delivery</div>
        <h1>Discover food<br>worth coming back for.</h1>
        <p class="hero-description">Explore local restaurants, discover new flavours, and find your next favourite meal on Foodzy.</p>
    </div>
</section>

<section class="cuisine-section">
    <h2 class="section-title">Explore cuisines</h2>
    <div class="cuisine-list">
        <div class="cuisine-chip">South Indian</div>
        <div class="cuisine-chip">Biryani</div>
        <div class="cuisine-chip">Chinese</div>
        <div class="cuisine-chip">North Indian</div>
        <div class="cuisine-chip">Tandoori</div>
        <div class="cuisine-chip">Italian</div>
        <div class="cuisine-chip">Arabian</div>
    </div>
</section>

<section class="restaurant-section">
<%
    List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
%>
    <div class="restaurant-heading">
        <h2>Restaurants near you</h2>
        <span style="font-size: 13px; color: #a1a1aa;"><%= restaurants != null ? restaurants.size() : 0 %> restaurants</span>
    </div>

<% if (restaurants != null && !restaurants.isEmpty()) { %>
    <div class="restaurant-grid">
<% for (Restaurant restaurant : restaurants) { %>
        <article class="restaurant-card">
            <div class="restaurant-image">
                <img src="<%= restaurant.getImagePath() %>" alt="<%= restaurant.getName() %>">
                <div class="status-badge <%= restaurant.isActive() ? "status-open" : "status-closed" %>">
                    <%= restaurant.isActive() ? "Open now" : "Closed" %>
                </div>
            </div>
            <div class="restaurant-content">
                <h3 class="restaurant-name"><%= restaurant.getName() %></h3>
                <div class="restaurant-cuisine"><%= restaurant.getCuisineType() %></div>
                <div class="restaurant-meta">
                    <div class="meta-item"><strong>★ <%= restaurant.getRating() %></strong></div>
                    <div class="meta-item">🕒 <%= restaurant.getDeliveryTime() %></div>
                </div>
                <div class="restaurant-address">📍 <%= restaurant.getAddress() %></div>
                <a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>" class="menu-button">View menu</a>
            </div>
        </article>
<% } %>
    </div>
<% } else { %>
    <div class="restaurant-card" style="padding: 40px; text-align: center;">
        <h2>No restaurants available</h2>
    </div>
<% } %>
</section>

<%@ include file="include/footer.jsp" %>

</body>
</html>