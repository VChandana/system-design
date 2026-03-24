package model;

import java.time.LocalDateTime;

public class LogMessage {
    private String content;
    private LogLevel level;
    private String namespace;
    private LocalDateTime timestamp;

    public LogMessage(String content, LogLevel level, String namespace, LocalDateTime timestamp) {
        this.content = content;
        this.level = level;
        this.namespace = namespace;
        this.timestamp = timestamp;
    }

    public String getContent() {
        return content;
    }

    public LogLevel getLevel() {
        return level;
    }

    public String getNamespace() {
        return namespace;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
