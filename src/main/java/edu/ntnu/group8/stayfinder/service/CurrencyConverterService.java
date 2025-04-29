package edu.ntnu.group8.stayfinder.service;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service class for converting currency amounts between different currencies.
 * The conversion is done using an external API that provides the latest exchange rates.
 */
@Service
public class CurrencyConverterService {

    // Logger for logging errors and information
    private static final Logger LOGGER = Logger.getLogger(CurrencyConverterService.class.getName());

    // The base URL of the external API for fetching exchange rates
    private static final String API_URL = "https://api.exchangerate-api.com/v4/latest/";

    /**
     * Converts an amount from one currency to another.
     *
     * This method fetches the exchange rates from an external API and calculates the converted amount
     * based on the given input.
     *
     * @param amount       The amount to be converted.
     * @param fromCurrency The currency code of the source currency (e.g., "USD").
     * @param toCurrency   The currency code of the target currency (e.g., "NOK").
     * @return An Optional containing the converted amount, or an empty Optional if the conversion fails.
     */
    public Optional<Double> convert(double amount, String fromCurrency, String toCurrency) {
        try {
            // Construct the URL for the API request based on the source currency
            String urlStr = API_URL + fromCurrency.toUpperCase();
            URL url = new URL(urlStr);

            // Open a connection to the API
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);  // Set connection timeout to 5 seconds
            conn.setReadTimeout(5000);     // Set read timeout to 5 seconds

            // Get the response code from the API
            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                LOGGER.log(Level.SEVERE, "Currency API call failed. Response code: " + responseCode);
                return Optional.empty();
            }

            // Read the response from the API
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            // Parse the response as a JSON object
            JSONObject json = new JSONObject(response.toString());
            JSONObject rates = json.getJSONObject("rates");

            // Check if the target currency is available in the response
            if (!rates.has(toCurrency.toUpperCase())) {
                LOGGER.log(Level.SEVERE, "Target currency not found: " + toCurrency);
                return Optional.empty();
            }

            // Get the exchange rate for the target currency
            double rate = rates.getDouble(toCurrency.toUpperCase());

            // Calculate and return the converted amount
            return Optional.of(amount * rate);

        } catch (Exception e) {
            // Log any errors that occur during the conversion process
            LOGGER.log(Level.SEVERE, "Error during currency conversion", e);
            return Optional.empty();
        }
    }
}
