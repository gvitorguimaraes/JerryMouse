package br.dev.gvitorguimaraes.jerrymouse.core;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import br.dev.gvitorguimaraes.jerrymouse.core.config.WebConfig;
import br.dev.gvitorguimaraes.jerrymouse.core.http.HttpMethod;
import br.dev.gvitorguimaraes.jerrymouse.core.http.JerryHttpRequest;
import br.dev.gvitorguimaraes.jerrymouse.core.http.JerryHttpResponse;
import br.dev.gvitorguimaraes.jerrymouse.core.http.JerryHttpServlet;
import br.dev.gvitorguimaraes.jerrymouse.core.http.StatusHttp;
import br.dev.gvitorguimaraes.jerrymouse.core.util.WebLogger;

public class WebServer {
	private ServerSocket serverSocket;
	
	public WebServer(int port) {
		try {
			
			WebLogger.welcome();
			this.serverSocket = new ServerSocket(port);
			WebLogger.info("JerryMouse server started on port "+port);
		}catch(IOException ex) {
			WebLogger.error("Could not initialize JerryMouse on port "+port);
			return;
		}
		
		while (true) {
			try {
				Socket socket = serverSocket.accept();
				handleRequest(socket);
				socket.close();
			}catch(IOException ex) {
				WebLogger.error("Couldn't handle client request");
			}
		}
	}
	
	public WebServer() {
		this(80);
	}
	
	private void handleRequest(Socket socket) {
		try {
			JerryHttpRequest request = buildRequest(socket);
//			WebLogger.info(request.toString());
			
			JerryHttpResponse response = handleStaticResource(request);
			if (response == null) {
				response = handleDinamicResource(request);
			}
//			WebLogger.info(response.toString());
			
			response.buildOutputStream(socket.getOutputStream());
			socket.getOutputStream().flush();
			socket.getOutputStream().close();
		}catch(IOException ex) {
			WebLogger.error("Error on Handle request " + ex.getMessage());
		}
	}
	
	private JerryHttpRequest buildRequest(Socket socket) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		String line = null;
		String httpMethod = null;
		String originalPath = null;
		String resourcePath = null;
		String payload = null;
		Map<String, String> quaryParams = new HashMap<String, String>();
		Map<String, String> headers = new HashMap<String, String>();
		
		//
		// extract metadata
		do {
			 line = br.readLine();
			 if (line != null && httpMethod == null ) {
				 
				 httpMethod = line.substring(0, line.indexOf(" "));
				 originalPath = line.substring(line.indexOf(" ")+1, line.lastIndexOf(" "));
				 
				 //
				 // extract path parameters
				 if (originalPath.contains("?")) {
					 int paramDelimiter = originalPath.indexOf("?") == -1 ? originalPath.length() : originalPath.indexOf("?");
					 resourcePath = originalPath.substring(0, paramDelimiter);
					 if (paramDelimiter > 0) {
						String parameterListStr = originalPath.substring(paramDelimiter+1);
						for (String param : parameterListStr.split("&")) {
							String[] paramTuple = param.split("=");
							quaryParams.put(paramTuple[0].toLowerCase(), paramTuple[1].trim());
						}
					 }
				 } else {
					 resourcePath = originalPath;
				 }
			 //
			 // extract headers
			 } else if (line != null) {
				 
				 if (line.contains(":")) {
					 String headerVet[] = line.split(":");
					 headers.put(headerVet[0].toLowerCase(), headerVet[1].trim());
				 }
			 }
//			 WebLogger.info("DEBUG - "+line);
		} while(line != null && !line.isBlank());
		
		if (httpMethod == null) {
			throw new IOException("Http method not defined");
		}
		
		//
		// extract payload
		String contentLengthHeader = headers.get("content-length");
		if (contentLengthHeader != null && !contentLengthHeader.isBlank()) {
			int length = Integer.parseInt(contentLengthHeader);
			char[] buff = new char[length];
			br.read(buff);
			payload = new String(buff);
		}
		
		return new JerryHttpRequest.Builder()
							 .httpMethod(httpMethod)
							 .path(resourcePath)
							 .parameters(quaryParams)
							 .headers(headers)
							 .payload(payload)
							 .build();
	}
	
	private JerryHttpResponse handleStaticResource(JerryHttpRequest request) {
		File webapps = ServletFinder.findWebappsDir();
		String completePath = webapps.getAbsolutePath()+request.getPath();
		try {
			if (Files.exists(Paths.get(completePath))) {
				byte[] content = Files.readAllBytes(Paths.get(completePath));
				String extension = completePath.substring(completePath.lastIndexOf(".")+1);
				
				return new JerryHttpResponse.Builder()
								.statusCode(StatusHttp.OK)
								.contentType(WebConfig.content.get(extension))
								.content(content)
								.build();
			}
		} catch (IOException e) {
			WebLogger.warn("Error to get content: "+completePath);
		}
		return null;
	}
	
	private JerryHttpResponse handleDinamicResource(JerryHttpRequest request) {
		try {
			
			JerryHttpServlet servlet = ServletFinder.find(request.getPath());
			if (servlet != null) {
				if(request.getHttpMethod().equals(HttpMethod.GET)) {
					return servlet.doGet(request);
				}
				else if (request.getHttpMethod().equals(HttpMethod.POST)) {
					return servlet.doPost(request);
				}
			}
			// TODO - this method will recovery the response object from the dinamic resource, validate and return;

			
			
			return  new JerryHttpResponse.Builder()
							.statusCode(StatusHttp.NOT_FOUND)
							.build();
					
		} catch (Exception e) {
			e.printStackTrace();
			return new JerryHttpResponse.Builder()
					.statusCode(StatusHttp.INTERNAL_SERVER_ERROR)
					.contentType(WebConfig.content.get("txt"))
					.content("Exception: "+e.getMessage())
					.build();
		}
	}
}
