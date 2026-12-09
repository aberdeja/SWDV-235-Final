@param edu.cwi.data.User user
@param java.util.List<edu.cwi.Order> orders

<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Orders</title>
</head>
<body>
    <h1>Orders for ${user.getUsername()}</h1>

    <h2>Create order</h2>
    <form method="post" action="/orders/create">
        <label>Order number
            <input type="text" name="orderNumber" required>
        </label>
        <label>Description
            <input type="text" name="description" required>
        </label>
        <label>Total
            <input type="number" name="total" step="0.01" required>
        </label>
        <button type="submit">Create order</button>
    </form>

    @if(orders.isEmpty())
        <p>No orders found.</p>
    @else
        <table>
            <thead>
                <tr><th>Order</th><th>Description</th><th>Total</th><th>Details</th></tr>
            </thead>
            <tbody>
                @for(edu.cwi.Order order : orders)
                    <tr>
                        <td>${order.getOrderNumber()}</td>
                        <td>${order.getDescription()}</td>
                        <td>${order.getTotal()}</td>
                        <td>
                            <form method="post" action="/orders">
                                <input type="hidden" name="resourceId" value="${order.getId()}">
                                <button type="submit">View</button>
                            </form>
                        </td>
                    </tr>
                @endfor
            </tbody>
        </table>
    @endif
</body>
</html>
