import java.io.IOException;

public class Client {
    public static void main(String[] args) {
        Downloader proxyDownloader = new FileDownloaderProxy();
        String sampleUrl = "https://www.google.com/images/branding/googlelogo/1x/googlelogo_color_272x92dp.png";
        String sampleDestination = "google_logo_downloaded_via_proxy.png";

        System.out.println("==================================================");
        System.out.println("CLIENT: Gọi đến Proxy để tải file.");
        System.out.println("CLIENT: Không cần cung cấp User-Agent.");
        System.out.println("==================================================");

        try {
            proxyDownloader.download(sampleUrl, sampleDestination);
        } catch (IOException e) {
            System.err.println("Client gặp lỗi: Không thể hoàn tất quá trình tải file.");
        }
    }
}