package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteordercreatedGenerated {
	public static final String JTE_NAME = "order-created.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,10,10,10,10,11,11,11,12,12,12,13,13,13,17,17,17,0,1,1,1,1};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, edu.cwi.Order order) {
		jteOutput.writeContent("\r\n<!doctype html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <title>Order Created</title>\r\n</head>\r\n<body>\r\n    <h1>Order created for ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(user.getUsername());
		jteOutput.writeContent("</h1>\r\n    <p><strong>Order:</strong> ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getOrderNumber());
		jteOutput.writeContent("</p>\r\n    <p><strong>Description:</strong> ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getDescription());
		jteOutput.writeContent("</p>\r\n    <p><strong>Total:</strong> ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getTotal());
		jteOutput.writeContent("</p>\r\n    <a href=\"/orders\">View all orders</a>\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		edu.cwi.Order order = (edu.cwi.Order)params.get("order");
		render(jteOutput, jteHtmlInterceptor, user, order);
	}
}
