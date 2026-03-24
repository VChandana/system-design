package logger;

import config.LoggerConfig;
import config.SinkConfig;
//import sink.ConsoleSink;
import sink.FileSink;
import sink.Sink;

import java.util.ArrayList;
import java.util.List;

public class LoggerFactory {

    public static Logger createLogger(LoggerConfig config) {

        List<Sink> sinks =new ArrayList<>();
        int rotationCount = 3;

        for(SinkConfig sc : config.getSinkConfigs()){
            if (sc.getSinkType().equalsIgnoreCase("FILE")) {
                sinks.add(new FileSink(
                        sc.getLogLevel(),
                        sc.getFileLocation(),
                        rotationCount
                ));
            }
//            else if (sc.getSinkType().equalsIgnoreCase("CONSOLE")) {
//                sinks.add(new ConsoleSink(sc.getLogLevel()));
//            }
            else {
                throw new IllegalArgumentException("Unsupported sink type");
            }
        }

        return new Logger(sinks);
    }
}