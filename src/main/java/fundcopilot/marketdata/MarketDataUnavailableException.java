// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package fundcopilot.marketdata;

public class MarketDataUnavailableException extends RuntimeException {
    public MarketDataUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
