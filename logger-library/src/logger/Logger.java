package logger;

import model.LogLevel;
import model.LogMessage;
import sink.Sink;

import java.time.LocalDateTime;

public class Logger {

    private LogLevel configuredLevel;
    private Sink sink;

    public Logger(LogLevel configuredLevel, Sink sink) {
        this.configuredLevel = configuredLevel;
        this.sink = sink;
    }

    public void log(LogLevel level, String namespace, String content) {

        if (level.ordinal() < configuredLevel.ordinal()) {
            return;
        }

        LogMessage message = new LogMessage(
                content,
                level,
                namespace,
                LocalDateTime.now()
        );

        sink.log(message);
    }
}