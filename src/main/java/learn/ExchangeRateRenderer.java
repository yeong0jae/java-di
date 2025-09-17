package learn;

public interface ExchangeRateRenderer {

    void render();

    void setExchangeRateProvider(ExchangeRateProvider provider);

    ExchangeRateProvider getExchangeRateProvider();
}
