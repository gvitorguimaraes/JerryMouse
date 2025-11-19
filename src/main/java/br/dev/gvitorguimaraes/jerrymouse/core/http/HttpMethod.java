package br.dev.gvitorguimaraes.jerrymouse.core.http;

public enum HttpMethod {
	GET,
	POST,
	PUT,
	DELETE,
	PATCH,
	HEAD,
	OPTIONS,
	TRACE,
	CONNECT;
	
	HttpMethod() {};
	
	public static HttpMethod getHttpMethodFromString(String method) {
		if (method != null) {
			for(HttpMethod httpMethod : HttpMethod.values()) {
				if (method.equals(httpMethod.toString())) {
					return httpMethod;
				}
			}
		}
		return null;
	}
}
