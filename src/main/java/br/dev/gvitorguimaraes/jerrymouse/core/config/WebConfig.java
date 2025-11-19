package br.dev.gvitorguimaraes.jerrymouse.core.config;

import java.nio.file.Path;
import java.util.HashMap;

public class WebConfig {
	
	public static final Path ROOT = Path.of(System.getProperty("user.dir"));
	public static final String DOCUMENT_FOLDER= ROOT.toString()+"/webapps"; 
	public static final String APP_ROOT="/web";
	
	public static HashMap<String, String> content = new HashMap<String, String>() {{
		put("html", 	"text/html");	
		put("htm", 		"text/html");
		put("jpg", 		"image/jpg");
		put("png", 		"image/png");
		put("jpeg", 	"image/jpeg");
		put("txt", 		"text/plain");
		put("json", 	"application/json");
		put("css", 		"text/css");
		put("js", 		"text/javascript");
		put("ico",		"image/x-icon");
	}};
}
