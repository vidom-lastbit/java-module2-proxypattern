import java.io.IOException;

public class FileDownloaderProxy implements Downloader {
    private static final String FIREFOX_USER_AGENT = 
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:99.0) Gecko/20100101 Firefox/99.0";
    private FileDownloader realDownloader;
    public FileDownloaderProxy() {
        this.realDownloader = new FileDownloader(FIREFOX_USER_AGENT);
        System.out.println("FileDownloaderProxy đã được tạo với User-Agent cố định (Firefox).");
    }

    @Override
    public void download(String urlString, String destinationPath) throws IOException {
        realDownloader.download(urlString, destinationPath);
    }
}