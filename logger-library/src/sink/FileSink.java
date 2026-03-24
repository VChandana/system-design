package sink;

import model.LogLevel;
import model.LogMessage;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;

public class FileSink implements Sink {

    private LogLevel minLevel;
    private String filePath;
    private int rotationCount;
    private long maxFileSize = 1024; // 1KB

    public FileSink(LogLevel minLevel, String filePath, int rotationCount) {
        this.minLevel = minLevel;
        this.filePath = filePath;
        this.rotationCount = rotationCount;
    }

    @Override
    public synchronized void log(LogMessage message) {

        if (message.getLevel().ordinal() < minLevel.ordinal()) {
            return;
        }

        try {

            File file = new File(filePath);

            // 🔁 rotation check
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
            // 🔁 Shift old files (use rotationCount)
            for (int i = rotationCount - 1; i >= 1; i--) {
                File oldFile = new File(filePath + "." + i + ".gz");
                if (oldFile.exists()) {
                    File newFile = new File(filePath + "." + (i + 1) + ".gz");
                    oldFile.renameTo(newFile);
                }
            }

            // 📦 Compress current log → .1.gz
            File currentLog = new File(filePath);
            File archive = new File(filePath + ".1.gz");

            try (
                    FileInputStream fis = new FileInputStream(currentLog);
                    FileOutputStream fos = new FileOutputStream(archive);
                    GZIPOutputStream gzip = new GZIPOutputStream(fos)
            ) {
                byte[] buffer = new byte[4096]; // better buffer
                int len;
                while ((len = fis.read(buffer)) > 0) {
                    gzip.write(buffer, 0, len);
                }
            }

            // 🧹 delete original file
            currentLog.delete();

    }
}