package sink;

import model.LogMessage;

public interface Sink {
    void log(LogMessage message);
}
