@param edu.cwi.data.User user
@param edu.cwi.Order order
@param java.util.List<edu.cwi.OrderItem> orderItems

<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Detail</title>
    <script>
        function deleteOrderItem(itemId) {
            if (confirm('Are you sure you want to delete this item?')) {
                fetch('/orders/items/' + itemId, {
                    method: 'DELETE'
                })
                .then(response => {
                    if (response.ok) {
                        location.reload();
                    } else {
                        alert('Failed to delete the item.');
                    }
                });
            }
        }
    </script>
</head>
<body>
    <h1>Order ${order.getOrderNumber()} for ${user.getUsername()}</h1>
    <p><strong>Description:</strong> ${order.getDescription()}</p>
    <p><strong>Total:</strong> ${order.getTotal()}</p>

    <h2>Add order item</h2>
    <form method="post" action="/orders/${order.getId()}/items">
        <input type="hidden" name="orderId" value="${order.getId()}">
        <label>Name
            <input type="text" name="name" required>
        </label>
        <label>Quantity
            <input type="number" name="quantity" min="1" required>
        </label>
        <label>Price
            <input type="number" name="price" step="0.01" required>
        </label>
        <button type="submit">Add item</button>
    </form>

    @if(orderItems.isEmpty())
        <p>No order items found.</p>
    @else
        <table>
            <thead>
                <tr><th>Item</th><th>Quantity</th><th>Price</th><th>Action</th></tr>
            </thead>
            <tbody>
                @for(edu.cwi.OrderItem item : orderItems)
                    <tr>
                        <td>${item.getName()}</td>
                        <td>${item.getQuantity()}</td>
                        <td>${item.getPrice()}</td>
                        <td>
                            <button type="button" onclick="deleteOrderItem(${item.getId()})">Delete</button>
                        </td>
                    </tr>
                @endfor
            </tbody>
        </table>
    @endif

    <a href="/orders">Back to orders</a>
</body>
</html>
