package config;

import model.LogLevel;

public class SinkConfig {

    private LogLevel logLevel;
    private String sinkType;
    private String fileLocation;

    public SinkConfig(LogLevel logLevel, String sinkType, String fileLocation) {
        this.logLevel = logLevel;
        this.sinkType = sinkType;
        this.fileLocation = fileLocation;
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    public String getSinkType() {
        return sinkType;
    }

    public String getFileLocation() {
        return fileLocation;
    }

}