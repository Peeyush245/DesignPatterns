package formatter;

import model.LogRecord;

public class PlainTextFormatter implements Formatter {
    @Override
    public String format(LogRecord record) {
        return record.getTimestamp() + " [" + record.getLevel() + "] ["
                + record.getThreadName() + "] " + record.getMessage();
    }
}
