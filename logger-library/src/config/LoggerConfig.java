package config;

import model.LogLevel;

import java.util.List;

public class LoggerConfig {

    private String timestampFormat;
    private List<SinkConfig> sinkConfigs;

    public LoggerConfig(String timestampFormat,List<SinkConfig> sinkConfigs) {
        this.timestampFormat = timestampFormat;
        this.sinkConfigs = sinkConfigs;
    }

    public String getTimestampFormat() {
        return timestampFormat;
    }

    public List<SinkConfig> getSinkConfigs() {
        return sinkConfigs;
    }
}