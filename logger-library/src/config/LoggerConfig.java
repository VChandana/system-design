package config;

import model.LogLevel;

public class LoggerConfig {

    private String timestampFormat;
    private LogLevel logLevel;
    private String sinkType;
    private String fileLocation;

    public LoggerConfig(String timestampFormat,
                        LogLevel logLevel,
                        String sinkType,
                        String fileLocation) {

        this.timestampFormat = timestampFormat;
        this.logLevel = logLevel;
        this.sinkType = sinkType;
        this.fileLocation = fileLocation;
    }

    public String getTimestampFormat() {
        return timestampFormat;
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