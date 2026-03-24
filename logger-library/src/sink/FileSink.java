package sink;

import model.LogMessage;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;

public class FileSink implements Sink {

    private String filePath;
    private long maxFileSize = 1024*1024;
    private int maxHistory = 2; // default 2, can be read from LoggerConfig

    public FileSink(String filePath, int maxHistory) {
        this.filePath = filePath;
        this.maxHistory = maxHistory;
    }

    @Override
    public synchronized void log(LogMessage message) {

        try {

            File file = new File(filePath);

            if (file.exists() && file.length() > maxFileSize) {
                rotateFile();
            }

            String formattedMessage = formatMessage(message);

            try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, true))) {
                writer.println(formattedMessage);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private String formatMessage(LogMessage message) {

        return message.getLevel()
                + " [" + message.getTimestamp() + "] "
                + message.getNamespace()
                + " "
                + message.getContent();
    }

    private void rotateFile() throws Exception {

        // Shift older files
        for (int i = maxHistory - 1; i >= 1; i--) {
            File older = new File(filePath + "." + i + ".gz");
            if (older.exists()) {
                File next = new File(filePath + "." + (i + 1) + ".gz");
                older.renameTo(next);
            }
        }

        // Compress current log → .1.gz
        File currentLog = new File(filePath);
        File firstArchive = new File(filePath + ".1.gz");

        try (
                FileInputStream fis = new FileInputStream(currentLog);
                FileOutputStream fos = new FileOutputStream(firstArchive);
                GZIPOutputStream gzip = new GZIPOutputStream(fos)
        ) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) > 0) {
                gzip.write(buffer, 0, len);
            }
        }

        currentLog.delete();
    }
}