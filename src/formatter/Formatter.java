package formatter;

import model.LogRecord;

public interface Formatter {
    String format(LogRecord record);
}