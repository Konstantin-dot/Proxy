public class RealHttpService implements HttpService {

    @Override
    public String get(String url) {
        try {
            System.out.println("Fetching from network: " + url);
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Content of " + url;
    }
}
