package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.RoomPricing;
import edu.ntnu.group8.stayfinder.entity.Currencies;
import edu.ntnu.group8.stayfinder.repository.CurrenciesRepository;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CurrencyConverterService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CurrencyConverterService.class);
    private static final String API_URL = "https://api.frankfurter.app/latest?from=";
    private final String selectedCurrency = "NOK";
    private final Map<String, Map<String, Double>> exchangeRateCache = new HashMap<>();
    private final Map<String, Long> cacheTimestamps = new HashMap<>();
    private static final long CACHE_EXPIRY_MS = 5 * 60 * 1000; // 5 minutes

    private List<String> cachedSupportedCurrencies = null;

    private final CurrenciesRepository currenciesRepository;

    @Autowired
    public CurrencyConverterService(CurrenciesRepository currenciesRepository) {
        this.currenciesRepository = currenciesRepository;
    }

    /**
     * Returns all supported currency codes from the database.
     */
    public List<String> getSupportedCurrencyCodes() {
        if (cachedSupportedCurrencies == null) {
            cachedSupportedCurrencies = currenciesRepository.findAll()
              .stream()
              .map(Currencies::getCurrencyCode)
              .map(String::toUpperCase)
              .collect(Collectors.toList());
        }
        return cachedSupportedCurrencies;
    }


    /**
     * Gets a currency code by its ID (from DB).
     */
    public Optional<String> getCurrencyCodeById(int id) {
        return currenciesRepository.findById(id)
                .map(Currencies::getCurrencyCode)
                .map(String::toUpperCase);
    }

    /**
     * Converts an amount from one currency to another.
     *
     * @param amount       the amount to convert
     * @param fromCurrency the source currency code
     * @param toCurrency   the target currency code
     * @return Optional containing converted amount or empty if failure
     */
    public Optional<Double> convert(double amount, String fromCurrency, String toCurrency) {
        try {
            fromCurrency = fromCurrency.toUpperCase();
            toCurrency = toCurrency.toUpperCase();

            List<String> supported = getSupportedCurrencyCodes();

            if (!supported.contains(fromCurrency)) {
                LOGGER.warn("Unsupported source currency: {}", fromCurrency);
                return Optional.empty();
            }
            if (!supported.contains(toCurrency)) {
                LOGGER.warn("Unsupported target currency: {}", toCurrency);
                return Optional.empty();
            }

            // if the currencies are the same, return the amount
            if (fromCurrency.equals(toCurrency)) {
                return Optional.of(amount);
            }

            // Check if cache is valid
            boolean useCache = exchangeRateCache.containsKey(fromCurrency)
              && cacheTimestamps.containsKey(fromCurrency)
              && (System.currentTimeMillis() - cacheTimestamps.get(fromCurrency)) < CACHE_EXPIRY_MS;

            Map<String, Double> rates;
            if (useCache) {
                rates = exchangeRateCache.get(fromCurrency);
            } else {
                String urlStr = API_URL + fromCurrency;
                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                int responseCode = conn.getResponseCode();
                if (responseCode != 200) {
                    LOGGER.error("Currency API call failed. Response code: {}", responseCode);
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

                if (!json.has("rates")) {
                    LOGGER.error("Currency API response missing 'rates': {}", response);
                    return Optional.empty();
                }

                JSONObject ratesJson = json.getJSONObject("rates");

                rates = new HashMap<>();
                for (String key : ratesJson.keySet()) {
                    rates.put(key.toUpperCase(), ratesJson.getDouble(key));
                }

                exchangeRateCache.put(fromCurrency, rates);
                cacheTimestamps.put(fromCurrency, System.currentTimeMillis());
            }

            if (!rates.containsKey(toCurrency)) {
                LOGGER.error("Target currency not found in rates: {}", toCurrency);
                return Optional.empty();
            }

            double rate = rates.get(toCurrency);
            double convertedAmount = amount * rate;
            return Optional.of(convertedAmount);

        } catch (Exception e) {
            LOGGER.error("Error during currency conversion", e);
            return Optional.empty();
        }
    }


}

