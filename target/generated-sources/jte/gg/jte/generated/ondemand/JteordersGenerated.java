package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteordersGenerated {
	public static final String JTE_NAME = "orders.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,10,10,10,10,26,26,28,28,34,34,36,36,36,37,37,37,38,38,38,41,41,41,41,41,41,41,41,41,46,46,49,49,52,52,52,0,1,1,1,1};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, java.util.List<edu.cwi.Order> orders) {
		jteOutput.writeContent("\r\n<!doctype html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <title>Orders</title>\r\n</head>\r\n<body>\r\n    <h1>Orders for ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(user.getUsername());
		jteOutput.writeContent("</h1>\r\n\r\n    <h2>Create order</h2>\r\n    <form method=\"post\" action=\"/orders/create\">\r\n        <label>Order number\r\n            <input type=\"text\" name=\"orderNumber\" required>\r\n        </label>\r\n        <label>Description\r\n            <input type=\"text\" name=\"description\" required>\r\n        </label>\r\n        <label>Total\r\n            <input type=\"number\" name=\"total\" step=\"0.01\" required>\r\n        </label>\r\n        <button type=\"submit\">Create order</button>\r\n    </form>\r\n\r\n    ");
		if (orders.isEmpty()) {
			jteOutput.writeContent("\r\n        <p>No orders found.</p>\r\n    ");
		} else {
			jteOutput.writeContent("\r\n        <table>\r\n            <thead>\r\n                <tr><th>Order</th><th>Description</th><th>Total</th><th>Details</th></tr>\r\n            </thead>\r\n            <tbody>\r\n                ");
			for (edu.cwi.Order order : orders) {
				jteOutput.writeContent("\r\n                    <tr>\r\n                        <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(order.getOrderNumber());
				jteOutput.writeContent("</td>\r\n                        <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(order.getDescription());
				jteOutput.writeContent("</td>\r\n                        <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(order.getTotal());
				jteOutput.writeContent("</td>\r\n                        <td>\r\n                            <form method=\"post\" action=\"/orders\">\r\n                                <input type=\"hidden\" name=\"resourceId\"");
				var __jte_html_attribute_0 = order.getId();
				if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
					jteOutput.writeContent(" value=\"");
					jteOutput.setContext("input", "value");
					jteOutput.writeUserContent(__jte_html_attribute_0);
					jteOutput.setContext("input", null);
					jteOutput.writeContent("\"");
				}
				jteOutput.writeContent(">\r\n                                <button type=\"submit\">View</button>\r\n                            </form>\r\n                        </td>\r\n                    </tr>\r\n                ");
			}
			jteOutput.writeContent("\r\n            </tbody>\r\n        </table>\r\n    ");
		}
		jteOutput.writeContent("\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		java.util.List<edu.cwi.Order> orders = (java.util.List<edu.cwi.Order>)params.get("orders");
		render(jteOutput, jteHtmlInterceptor, user, orders);
	}
}
