package logger;

import config.LoggerConfig;
import sink.FileSink;
import sink.Sink;

public class LoggerFactory {

    public static Logger createLogger(LoggerConfig config) {

        Sink sink;
        int rotationCount = 3;

        if (config.getSinkType().equalsIgnoreCase("FILE")) {
            sink = new FileSink(config.getFileLocation(),rotationCount);
        } else {
            throw new IllegalArgumentException("Unsupported sink type");
        }

        return new Logger(config.getLogLevel(), sink);
    }
}