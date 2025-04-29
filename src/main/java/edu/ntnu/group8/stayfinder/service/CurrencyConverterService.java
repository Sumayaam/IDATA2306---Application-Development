package edu.ntnu.group8.stayfinder.service;

import org.json.JSONObject;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service class for converting currency amounts between different currencies.
 * The conversion is done using an external API that provides the latest exchange rates.
 */
@Service
public class CurrencyConverterService {

    private static final Logger LOGGER = Logger.getLogger(CurrencyConverterService.class.getName());
    private static final String API_URL = "https://api.exchangerate-api.com/v4/latest/";

    // Map of currency IDs to currency codes
    private static final Map<Integer, String> SUPPORTED_CURRENCIES = Map.of(
            1, "EUR",
            2, "USD",
            3, "GBP",
            4, "NOK",
            5, "SGD"
    );

    /**
     * Returns all supported currency codes.
     */
    public List<String> getSupportedCurrencyCodes() {
        return new ArrayList<>(SUPPORTED_CURRENCIES.values());
    }

    /**
     * Converts currency ID to its code (e.g., 1 -> "EUR").
     */
    public Optional<String> getCurrencyCodeById(int id) {
        return Optional.ofNullable(SUPPORTED_CURRENCIES.get(id));
    }

    /**
     * Converts an amount from one currency to another using currency codes.
     */
    public Optional<Double> convert(double amount, String fromCurrency, String toCurrency) {
        try {
            if (!SUPPORTED_CURRENCIES.containsValue(fromCurrency.toUpperCase()) ||
                    !SUPPORTED_CURRENCIES.containsValue(toCurrency.toUpperCase())) {
                LOGGER.warning("Unsupported currency: " + fromCurrency + " or " + toCurrency);
                return Optional.empty();
            }

            String urlStr = API_URL + fromCurrency.toUpperCase();
            URL url = new URL(urlStr);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                LOGGER.log(Level.SEVERE, "Currency API call failed. Response code: " + responseCode);
                return Optional.empty();
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());
            JSONObject rates = json.getJSONObject("rates");

            if (!rates.has(toCurrency.toUpperCase())) {
                LOGGER.log(Level.SEVERE, "Target currency not found: " + toCurrency);
                return Optional.empty();
            }

            double rate = rates.getDouble(toCurrency.toUpperCase());
            return Optional.of(amount * rate);

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error during currency conversion", e);
            return Optional.empty();
        }
    }
}
