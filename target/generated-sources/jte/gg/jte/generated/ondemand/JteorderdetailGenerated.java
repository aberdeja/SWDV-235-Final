package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteorderdetailGenerated {
	public static final String JTE_NAME = "order-detail.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,27,27,27,27,27,27,27,28,28,28,29,29,29,32,32,32,32,33,33,33,33,33,33,33,33,33,46,46,48,48,54,54,56,56,56,57,57,57,58,58,58,60,60,60,60,63,63,66,66,71,71,71,0,1,2,2,2,2};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, edu.cwi.Order order, java.util.List<edu.cwi.OrderItem> orderItems) {
		jteOutput.writeContent("\r\n<!doctype html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <title>Order Detail</title>\r\n    <script>\r\n        function deleteOrderItem(itemId) {\r\n            if (confirm('Are you sure you want to delete this item?')) {\r\n                fetch('/orders/items/' + itemId, {\r\n                    method: 'DELETE'\r\n                })\r\n                .then(response => {\r\n                    if (response.ok) {\r\n                        location.reload();\r\n                    } else {\r\n                        alert('Failed to delete the item.');\r\n                    }\r\n                });\r\n            }\r\n        }\r\n    </script>\r\n</head>\r\n<body>\r\n    <h1>Order ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(order.getOrderNumber());
		jteOutput.writeContent(" for ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(user.getUsername());
		jteOutput.writeContent("</h1>\r\n    <p><strong>Description:</strong> ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getDescription());
		jteOutput.writeContent("</p>\r\n    <p><strong>Total:</strong> ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getTotal());
		jteOutput.writeContent("</p>\r\n\r\n    <h2>Add order item</h2>\r\n    <form method=\"post\" action=\"/orders/");
		jteOutput.setContext("form", "action");
		jteOutput.writeUserContent(order.getId());
		jteOutput.setContext("form", null);
		jteOutput.writeContent("/items\">\r\n        <input type=\"hidden\" name=\"orderId\"");
		var __jte_html_attribute_0 = order.getId();
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
			jteOutput.writeContent(" value=\"");
			jteOutput.setContext("input", "value");
			jteOutput.writeUserContent(__jte_html_attribute_0);
			jteOutput.setContext("input", null);
			jteOutput.writeContent("\"");
		}
		jteOutput.writeContent(">\r\n        <label>Name\r\n            <input type=\"text\" name=\"name\" required>\r\n        </label>\r\n        <label>Quantity\r\n            <input type=\"number\" name=\"quantity\" min=\"1\" required>\r\n        </label>\r\n        <label>Price\r\n            <input type=\"number\" name=\"price\" step=\"0.01\" required>\r\n        </label>\r\n        <button type=\"submit\">Add item</button>\r\n    </form>\r\n\r\n    ");
		if (orderItems.isEmpty()) {
			jteOutput.writeContent("\r\n        <p>No order items found.</p>\r\n    ");
		} else {
			jteOutput.writeContent("\r\n        <table>\r\n            <thead>\r\n                <tr><th>Item</th><th>Quantity</th><th>Price</th><th>Action</th></tr>\r\n            </thead>\r\n            <tbody>\r\n                ");
			for (edu.cwi.OrderItem item : orderItems) {
				jteOutput.writeContent("\r\n                    <tr>\r\n                        <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(item.getName());
				jteOutput.writeContent("</td>\r\n                        <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(item.getQuantity());
				jteOutput.writeContent("</td>\r\n                        <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(item.getPrice());
				jteOutput.writeContent("</td>\r\n                        <td>\r\n                            <button type=\"button\" onclick=\"deleteOrderItem(");
				jteOutput.setContext("button", "onclick");
				jteOutput.writeUserContent(item.getId());
				jteOutput.setContext("button", null);
				jteOutput.writeContent(")\">Delete</button>\r\n                        </td>\r\n                    </tr>\r\n                ");
			}
			jteOutput.writeContent("\r\n            </tbody>\r\n        </table>\r\n    ");
		}
		jteOutput.writeContent("\r\n\r\n    <a href=\"/orders\">Back to orders</a>\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		edu.cwi.Order order = (edu.cwi.Order)params.get("order");
		java.util.List<edu.cwi.OrderItem> orderItems = (java.util.List<edu.cwi.OrderItem>)params.get("orderItems");
		render(jteOutput, jteHtmlInterceptor, user, order, orderItems);
	}
}
