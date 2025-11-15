package utils;

	import java.io.FileWriter;
	import java.io.IOException;
	import java.io.PrintWriter;
	import java.time.LocalDateTime;
	import java.time.format.DateTimeFormatter;

	public class ReportUtil {

	    private static final String REPORT_PATH = "report.txt";
	    private static final DateTimeFormatter TF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	    public static synchronized void log(String level, String message) {
	        try (FileWriter fw = new FileWriter(REPORT_PATH, true);
	             PrintWriter pw = new PrintWriter(fw)) {

	            String time = LocalDateTime.now().format(TF);
	            pw.printf("[%s] %-7s - %s%n", time, level, message);

	        } catch (IOException e) {
	            System.out.println("Failed to write report: " + e.getMessage());
	        }
	    }

	    public static void info(String message) {
	        log("INFO", message);
	    }

	    public static void warn(String message) {
	        log("WARN", message);
	    }

	    public static void error(String message) {
	        log("ERROR", message);
	    
	}

	
	
	
	
	
	
	
	
	
	
}
