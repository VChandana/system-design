import config.LoggerConfig;
import logger.Logger;
import logger.LoggerFactory;
import model.LogLevel;

public class Main {

    public static void main(String[] args) {

        LoggerConfig config = new LoggerConfig(
                "dd-MM-yyyy HH:mm:ss",
                LogLevel.INFO,
                "FILE",
                "application.log"
        );

        Logger logger = LoggerFactory.createLogger(config);

        logger.log(LogLevel.DEBUG, "PaymentService", "Debug message - should not print");

        logger.log(LogLevel.INFO, "PaymentService", "Empty txnIds Nothing to fetch");

        logger.log(LogLevel.WARN, "UserService", "No user found for phone number");

        logger.log(LogLevel.ERROR, "OrderService", "Order processing failed");

    }
}