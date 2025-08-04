public class Main {
    public static void main(String[] args) {

        HttpService httpService = new CachingProxy(new RealHttpService());

        long start = System.currentTimeMillis();
        System.out.println(httpService.get("https://example.com"));
        System.out.println("First call took: " + (System.currentTimeMillis() - start) + " ms");

        start = System.currentTimeMillis();
        System.out.println(httpService.get("https://example.com"));
        System.out.println("Second call took: " + (System.currentTimeMillis() - start) + " ms");
    }
}
