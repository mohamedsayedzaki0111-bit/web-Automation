package Utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class logUtils {
    private static Logger logger() {
        return LogManager.getLogger(Thread.currentThread().getStackTrace()[3].getClassName());
    }

    public static void info(String message) {
        logger().info(message);
    }

    public static void error(String message) {
        logger().error(message);
    }

    public static void warn(String message) {logger().warn(message);}

}