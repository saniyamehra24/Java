package log;

import org.apache.logging.log4j.*;
//import org.apache.logging.log4j.Logger;

public class LogPractice {
	private static Logger Log=LogManager.getLogger(LogPractice.class.getName());
	public static void main(String[] args) {
		Log.debug("Hello");
		Log.error("Error Found");
		Log.info("Code ran successfully");
		Log.fatal("Exception found!");
	}
}
