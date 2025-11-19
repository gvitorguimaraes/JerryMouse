package br.dev.gvitorguimaraes.jerrymouse.core.datastructures;

public class ServletInfo {
	private String path;
	private String method;
	private Class<?> clazz;
	
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public Class<?> getClazz() {
		return clazz;
	}
	public void setClazz(Class<?> clazz) {
		this.clazz = clazz;
	}
}
