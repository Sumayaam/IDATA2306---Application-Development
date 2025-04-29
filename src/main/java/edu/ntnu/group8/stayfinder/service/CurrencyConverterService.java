package edu.ntnu.group8.stayfinder.service;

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
    private static final String API_URL = "https://api.exchangerate.host/latest?base=";

    private final CurrenciesRepository currenciesRepository;

    @Autowired
    public CurrencyConverterService(CurrenciesRepository currenciesRepository) {
        this.currenciesRepository = currenciesRepository;
    }

    /**
     * Returns all supported currency codes from the database.
     */
    public List<String> getSupportedCurrencyCodes() {
        return currenciesRepository.findAll()
                .stream()
                .map(Currencies::getCurrencyCode)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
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

            if (!supported.contains(fromCurrency) || !supported.contains(toCurrency)) {
                LOGGER.warn("Unsupported currency code: {} or {}", fromCurrency, toCurrency);
                return Optional.empty();
            }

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
            JSONObject rates = json.getJSONObject("rates");

            if (!rates.has(toCurrency)) {
                LOGGER.error("Target currency not found in rates: {}", toCurrency);
                return Optional.empty();
            }

            double rate = rates.getDouble(toCurrency);
            double convertedAmount = amount * rate;
            return Optional.of(convertedAmount);

        } catch (Exception e) {
            LOGGER.error("Error during currency conversion", e);
            return Optional.empty();
        }
    }
}
