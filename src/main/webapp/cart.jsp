<%@ page import="java.util.Map" %>
<%@ page import="com.tap.model.Menu" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Foodzy | Your Cart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/restaurant.css">
</head>
<body>

<%
    Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
    Map<Integer, Menu> cartMenus = (Map<Integer, Menu>) session.getAttribute("cartMenus");
    double subtotal = 0;
    int totalItems = 0;

    if (cart != null && cartMenus != null) {
        for (Integer menuId : cart.keySet()) {
            Menu menu = cartMenus.get(menuId);
            if (menu != null) {
                int quantity = cart.get(menuId);
                subtotal += menu.getPrice() * quantity;
                totalItems += quantity;
            }
        }
    }
    double deliveryCharge = 0;
    double total = subtotal + deliveryCharge;
%>

<%@ include file="include/navbar.jsp" %>

<main class="page">
<% if (cart != null && !cart.isEmpty() && cartMenus != null && !cartMenus.isEmpty()) { %>
    <div class="page-heading">
        <div>
            <a href="restaurant" style="color: #b6ff3b; text-decoration: none; font-size: 13px; font-weight: 600; display: inline-block; margin-bottom: 12px;">← Continue shopping</a>
            <h1>Your order</h1>
            <p style="color: #a1a1aa; font-size: 14px; margin-top: 4px;">Review your selected dishes before continuing.</p>
        </div>
    </div>

    <section class="cart-layout">
        <div class="order-card">
            <div style="padding: 16px 20px; border-bottom: 1px solid #27272a; display: flex; justify-content: space-between; align-items: center;">
                <h2 style="font-size: 16px; font-weight: 700; color: #ffffff;">Selected dishes</h2>
                <span style="font-size: 12px; color: #a1a1aa;"><%= totalItems %> items</span>
            </div>
            <% for (Integer menuId : cart.keySet()) {
                Menu menu = cartMenus.get(menuId);
                if (menu == null) continue;
                int quantity = cart.get(menuId);
                double itemTotal = menu.getPrice() * quantity;
            %>
            <article class="cart-item">
                <div class="cart-item-image">
                    <img src="<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>">
                </div>
                <div>
                    <h3 class="item-name"><%= menu.getItemName() %></h3>
                    <div class="item-unit-price">&#8377;<%= String.format("%.2f", menu.getPrice()) %> each</div>
                    <div style="display: flex; justify-content: space-between; align-items: center; margin-top: 12px;">
                        <div class="quantity-control">
                            <a href="cart?action=decrease&menuId=<%= menuId %>" class="quantity-button">-</a>
                            <span class="quantity-value"><%= quantity %></span>
                            <a href="cart?action=increase&menuId=<%= menuId %>" class="quantity-button">+</a>
                        </div>
                        <strong style="color: #ffffff; font-size: 15px;">&#8377;<%= String.format("%.2f", itemTotal) %></strong>
                    </div>
                </div>
            </article>
            <% } %>
        </div>

        <aside class="summary-card">
            <h2 style="font-size: 18px; font-weight: 700; color: #ffffff; margin-bottom: 16px;">Bill summary</h2>
            <div class="summary-row">
                <span>Food subtotal</span>
                <strong style="color: #ffffff;">&#8377;<%= String.format("%.2f", subtotal) %></strong>
            </div>
            <div class="summary-row">
                <span>Delivery</span>
                <strong style="color: #b6ff3b;">Free</strong>
            </div>
            <hr style="border: none; border-top: 1px solid #27272a; margin: 16px 0;">
            <div style="display: flex; justify-content: space-between; font-size: 16px; font-weight: 700; margin-bottom: 20px; color: #ffffff;">
                <span>Total</span>
                <span style="color: #b6ff3b;">&#8377;<%= String.format("%.2f", total) %></span>
            </div>
            <button type="button" class="checkout-button">Continue to checkout</button>
        </aside>
    </section>
<% } else { %>
    <div class="order-card" style="padding: 60px; text-align: center;">
        <h2 style="font-size: 22px; color: #ffffff; margin-bottom: 8px;">Your cart is empty</h2>
        <p style="color: #a1a1aa; font-size: 14px; margin-bottom: 20px;">Discover something delicious and add it to your order.</p>
        <a href="restaurant" class="menu-button" style="max-width: 200px; margin: 0 auto; display: inline-flex;">Browse restaurants</a>
    </div>
<% } %>
</main>

<%@ include file="include/footer.jsp" %>

</body>
</html>