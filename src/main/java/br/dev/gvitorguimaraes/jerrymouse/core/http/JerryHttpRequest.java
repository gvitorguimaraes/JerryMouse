package br.dev.gvitorguimaraes.jerrymouse.core.http;

import java.util.HashMap;
import java.util.Map;

public class JerryHttpRequest {
	private HttpMethod httpMethod;
	private String path;
	private Map<String, String> params;
	private Map<String, String> headers;
	private String payload;
	
	private JerryHttpRequest() {}
	private JerryHttpRequest(Builder builder) {
		this.httpMethod = builder.httpMethod;
		this.path = builder.path;
		this.params = builder.params;
		this.headers = builder.headers;
		this.payload = builder.payload;
	}
	
	public static class Builder {
		private HttpMethod httpMethod;
		private String path;
		private Map<String, String> params;
		private Map<String, String> headers;
		private String payload;
		
		public Builder() {
		}
		
		public Builder httpMethod(String httpMethod) {
			this.httpMethod = HttpMethod.getHttpMethodFromString(httpMethod);
			return this;
		}
		
		public Builder path(String path) {
			this.path = path;
			return this;
		}
		
		public Builder parameters(Map<String, String> parameters) {
			this.params = parameters;
			return this;
		}
		
		public Builder addParameter(String parameter, String value) {
			if (this.params == null) this.params = new HashMap<String, String>();
			this.params.put(parameter.toLowerCase(), value);
			return this;
		}
		
		public Builder headers(Map<String, String> headers) {
			this.headers = headers;
			return this;
		}
		
		public Builder addHeader(String header, String value) {
			if (this.headers == null) this.headers = new HashMap<String, String>();
			this.headers.put(header.toLowerCase(), value);
			return this;
		}
		
		public Builder payload(String payload) {
			this.payload = payload;
			return this;
		}
		
		public JerryHttpRequest build() {
			return new JerryHttpRequest(this);
		}
	}
	
	public HttpMethod getHttpMethod() {
		return httpMethod;
	}
	public String getPath() {
		return path;
	}
	public Map<String, String> getParams() {
		return params;
	}
	public String getParameter(String key) {
		return this.params.get(key.toLowerCase());
	}
	public Map<String, String> getHeaders() {
		return headers;
	}
	public String getHeader(String header) {
		return this.headers.get(header.toLowerCase());
	}
	public String getPayload() {
		return this.payload;
	}
	
	@Override
	public String toString() {
		String paramsStr = this.params != null && !this.params.isEmpty() ? " Params "+this.params.toString() : "";
		String headersStr = this.headers != null && !this.headers.isEmpty() ? " Headers "+this.headers.toString() : "";
		return ("Request [httpMethod=" + httpMethod.toString() + ", path=" + path + "]" + paramsStr + headersStr);
	}
	
}
