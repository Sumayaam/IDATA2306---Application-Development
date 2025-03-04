package edu.ntnu.group8.stayfinder.price;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONObject;

/**
 * CurrencyConverter class fetches real-time exchange rates from an API and converts currencies.
 *
 * <p>Supported currencies depend on the API response.</p>
 */
public class CurrencyConverter {
    private static final Logger LOGGER = Logger.getLogger(CurrencyConverter.class.getName());
    private static final String API_URL = "https://api.exchangerate-api.com/v4/latest/";

    /**
     * Converts a given amount from one currency to another using real-time exchange rates.
     *
     * @param amount The amount to be converted.
     * @param from The currency code of the original currency (e.g., USD, EUR, NOK, GBP, SGD).
     * @param to The currency code of the target currency.
     * @return The converted amount in the target currency, or -1 if an error occurs.
     */
    public static double convertCurrency(double amount, String from, String to) {
        try {
            // Construct API URL
            String urlString = API_URL + from;
            URI uri = URI.create(urlString);
            URL url = uri.toURL();

            // Open connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);  // Set timeout to 5 seconds
            conn.setReadTimeout(5000);

            // Check response code
            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                LOGGER.log(Level.SEVERE, "API request failed with response code: " + responseCode);
                return -1;
            }

            // Read API response
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Parse JSON response
            JSONObject json = new JSONObject(response.toString());
            if (!json.getJSONObject("rates").has(to)) {
                LOGGER.log(Level.SEVERE, "Invalid target currency: " + to);
                return -1;
            }
            double rate = json.getJSONObject("rates").getDouble(to);

            // Convert amount
            return amount * rate;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error occurred during currency conversion", e);
            return -1;
        }
    }

    /**
     * Main method to test the currency conversion functionality.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        double usdAmount = 100;  // Amount in USD
        double eurAmount = convertCurrency(usdAmount, "USD", "EUR");  // Convert to EUR
        if (eurAmount != -1) {
            System.out.println("100 USD is " + eurAmount + " EUR");
        } else {
            System.out.println("Currency conversion failed.");
        }
    }
}
