package br.dev.gvitorguimaraes.jerrymouse.core.http;

public abstract class JerryHttpServlet {
	public abstract JerryHttpResponse doGet(JerryHttpRequest request);
	public abstract JerryHttpResponse doPost(JerryHttpRequest request);
}