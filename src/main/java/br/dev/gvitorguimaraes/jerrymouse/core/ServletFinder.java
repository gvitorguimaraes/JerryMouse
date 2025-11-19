package br.dev.gvitorguimaraes.jerrymouse.core;

import java.io.File;
import java.net.URL;

import br.dev.gvitorguimaraes.jerrymouse.core.annotations.JerryServlet;
import br.dev.gvitorguimaraes.jerrymouse.core.http.JerryHttpServlet;

public class ServletFinder {
	
	public static JerryHttpServlet find(String path) {
	    try {
	        ClassLoader cl = Thread.currentThread().getContextClassLoader();
	        var roots = cl.getResources("");

	        while (roots.hasMoreElements()) {
	            var root = new File(roots.nextElement().toURI());
	            var hit = scan(root, root, cl, path);
	            if (hit != null) return hit;
	        }
	        return null;
	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}

	private static JerryHttpServlet scan(File base, File cur, ClassLoader cl, String path) {
	    for (File f : cur.listFiles()) {
	        if (f.isDirectory()) {
	            var hit = scan(base, f, cl, path);
	            if (hit != null) return hit;
	            continue;
	        }

	        if (!f.getName().endsWith(".class")) continue;

	        var className = base.toPath()
	                .relativize(f.toPath())
	                .toString()
	                .replace('/', '.')
	                .replace('\\', '.')
	                .replace(".class", "");

	        try {
	            var c = Class.forName(className, false, cl);
	            var ann = c.getAnnotation(JerryServlet.class);
	            if (ann == null) continue;

	            if (ann.path().equals(path)) {
	                return (JerryHttpServlet) c.getDeclaredConstructor().newInstance();
	            }
	        } catch (Throwable ignored) {}
	    }
	    return null;
	}
	
	public static File findWebappsDir() {
	    URL url = Thread.currentThread()
	            .getContextClassLoader()
	            .getResource("webapps/");

	    if (url == null) return null;
	    return new File(url.getPath());
	}
}
