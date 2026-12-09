@param edu.cwi.data.User user
@param edu.cwi.Order order

<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Created</title>
</head>
<body>
    <h1>Order created for ${user.getUsername()}</h1>
    <p><strong>Order:</strong> ${order.getOrderNumber()}</p>
    <p><strong>Description:</strong> ${order.getDescription()}</p>
    <p><strong>Total:</strong> ${order.getTotal()}</p>
    <a href="/orders">View all orders</a>
</body>
</html>
