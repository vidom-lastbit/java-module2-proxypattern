import java.io.IOException;
public interface Downloader {
    void download(String urlString, String destinationPath) throws IOException;
}