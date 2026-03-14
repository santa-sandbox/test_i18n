package test_i18n;

import java.util.ResourceBundle;

public class App {
	private static final ResourceBundle bundle = ResourceBundle.getBundle("messages");
	 
    public static void main(String[] args) {
        String greeting = bundle.getString("greeting");
        String farewell = bundle.getString("farewell");
        String title = bundle.getString("app.title");
        System.out.println(greeting + " - " + farewell + " - " + title);
    }
}
