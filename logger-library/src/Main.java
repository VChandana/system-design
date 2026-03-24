import config.LoggerConfig;
import config.SinkConfig;
import logger.Logger;
import logger.LoggerFactory;
import model.LogLevel;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<SinkConfig> sinkConfigs = List.of(
                new SinkConfig(LogLevel.INFO, "FILE", "info.log"),
                new SinkConfig(LogLevel.ERROR, "FILE", "error.log")
        );

        LoggerConfig config = new LoggerConfig("dd-MM-yyyy", sinkConfigs);;

        Logger logger = LoggerFactory.createLogger(config);

        logger.log(LogLevel.DEBUG, "PaymentService", "Debug message - should not print");

        logger.log(LogLevel.INFO, "PaymentService", "Empty txnIds Nothing to fetch");

        logger.log(LogLevel.WARN, "UserService", "No user found for phone number");

        logger.log(LogLevel.ERROR, "OrderService", "Order processing failed");

        logger.log(LogLevel.DEBUG, "PaymentService", "Debug message - should not print");

        logger.log(LogLevel.INFO, "PaymentService", "Empty txnIds Nothing to fetch");

        logger.log(LogLevel.WARN, "UserService", "No user found for phone number");

        logger.log(LogLevel.ERROR, "OrderService", "Order processing failed");

        logger.log(LogLevel.DEBUG, "PaymentService", "Debug message - should not print");

        logger.log(LogLevel.INFO, "PaymentService", "Empty txnIds Nothing to fetch");

        logger.log(LogLevel.WARN, "UserService", "No user found for phone number");

        logger.log(LogLevel.ERROR, "OrderService", "Order processing failed");

    }
}