package logger;

import model.LogLevel;
import model.LogMessage;
import sink.Sink;

import java.time.LocalDateTime;
import java.util.List;

public class Logger {

    private List<Sink> sinks;

    public Logger(List<Sink> sinks) {
        this.sinks = sinks;
    }

    public void log(LogLevel level, String content, String namespace) {

        LogMessage message = new LogMessage(
                content,
                level,
                namespace,
                LocalDateTime.now()
        );

        for(Sink sink : sinks){
            sink.log(message);
        }

    }
}