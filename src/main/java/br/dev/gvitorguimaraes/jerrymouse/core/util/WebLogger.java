package br.dev.gvitorguimaraes.jerrymouse.core.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WebLogger {
	
	public static void welcome() {
		System.out.println("       _                      __  __ ");
		System.out.println("      | |                    |  \\/  |");
		System.out.println("      | | ___ _ __ _ __ _   _| \\  / | ___  _   _ ___  ___ 			by gvitor");
		System.out.println("  _   | |/ _ \\ '__| '__| | | | |\\/| |/ _ \\| | | / __|/ _ \\		for educational purposes");
		System.out.println(" | |__| |  __/ |  | |  | |_| | |  | | (_) | |_| \\__ \\  __/");
		System.out.println("  \\____/ \\___|_|  |_|   \\__, |_|  |_|\\___/ \\__,_|___/\\___|");
		System.out.println("                         __/ | ");
		System.out.println("                        |___/ ");
		System.out.println("");
	}
	
	private static void print(String prefix, String logMessage, String... args) {
		if (args != null && args.length > 0 && logMessage.contains("{}")) {
			// TODO - implement
		}
		String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
		if (prefix.equals("ERROR")) {
			System.err.println(" "+dateTime+" - ["+prefix+"]: "+logMessage);
		}
		else
		{
			System.out.println(" "+dateTime+" - ["+prefix+"]: "+logMessage);
		}
	}
	
	public static void info(String logMessage, String... args) {
		print("INFO", logMessage, args);
	}
	
	public static void warn(String logMessage, String... args) {
		print("WARN", logMessage, args);
	}
	
	public static void error(String logMessage, String... args) {
		print("ERROR", logMessage, args);
	}
	
}
