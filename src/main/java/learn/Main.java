package learn;

public class Main {

    public static void main(String[] args) {
        ExchangeRateSupportFactory factory = ExchangeRateSupportFactory.getInstance();
        ExchangeRateRenderer renderer = factory.getExchangeRateRenderer();
        renderer.render();
    }
}
