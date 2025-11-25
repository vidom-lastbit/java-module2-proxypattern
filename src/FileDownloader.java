import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class FileDownloader implements Downloader {
    private final String userAgent;
    public FileDownloader(String userAgent) {
        this.userAgent = userAgent;
    }

    @Override
    public void download(String urlString, String destinationPath) throws IOException {
        System.out.println("--- Bắt đầu tải file ---");
        System.out.println("URL: " + urlString);
        System.out.println("Sử dụng User-Agent: " + userAgent);
        URL url = new URL(urlString);
        URLConnection connection = url.openConnection();
        connection.setRequestProperty("User-Agent", userAgent);
        try (InputStream inputStream = connection.getInputStream();
             FileOutputStream outputStream = new FileOutputStream(destinationPath)) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            long totalBytes = 0;
            
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }

            System.out.println("Đã tải thành công " + totalBytes + " bytes.");
            System.out.println("Lưu tại: " + destinationPath);

        } catch (IOException e) {
            System.err.println("Lỗi trong quá trình tải file: " + e.getMessage());
            throw e;
        }
    }
}