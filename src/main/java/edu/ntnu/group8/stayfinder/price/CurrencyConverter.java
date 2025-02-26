package edu.ntnu.group8.stayfinder.price;

/**
 * CurrencyConverter class fetches real-time exchange rates from an API and converts currencies.
 *
 * Supported currencies: USD, EUR, NOK, GBP, SGD.
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class CurrencyConverter {

    /**
     * Converts a given amount from one currency to another using real-time exchange rates.
     *
     * @param amount The amount to be converted.
     * @param from The currency code of the original currency (USD, EUR, NOK, GBP, SGD).
     * @param to The currency code of the target currency (USD, EUR, NOK, GBP, SGD).
     * @return The converted amount in the target currency.
     */
    public static double convertCurrency(double amount, String from, String to) {
        try {
            // Get exchange rates from API
            String urlString = "https://api.exchangerate-api.com/v4/latest/" + from;
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Read API response
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Convert JSON response into a Java object
            JSONObject json = new JSONObject(response.toString());
            double rate = json.getJSONObject("rates").getDouble(to);

            // Convert amount
            return amount * rate;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * Main method to test the currency conversion.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        double usdAmount = 100;  // Amount in USD
        double eurAmount = convertCurrency(usdAmount, "USD", "EUR");  // Convert to EUR
        System.out.println("100 USD is " + eurAmount + " EUR");
    }
}
