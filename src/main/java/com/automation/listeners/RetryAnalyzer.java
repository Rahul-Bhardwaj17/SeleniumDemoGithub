package com.automation.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.automation.config.ConfigReader;
import java.util.logging.Logger;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int DEFAULT_MAX_RETRY = 1;
    private static final Logger log = Logger.getLogger(RetryAnalyzer.class.getName());
    private int retryCount = 0;
    private final int maxRetry = resolveMaxRetry();

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetry) {
            retryCount++;
            log.warning(
                "Retrying " + result.getMethod().getMethodName()
                    + " | attempt " + retryCount + " of " + maxRetry);
            return true;
        }
        return false;
    }

    private int resolveMaxRetry() {
        String systemValue = System.getProperty("retry.count");
        int fromSystem = parsePositiveInt(systemValue);
        if (fromSystem >= 0) {
            return fromSystem;
        }

        int fromConfig = parsePositiveInt(ConfigReader.get("retry.count"));
        if (fromConfig >= 0) {
            return fromConfig;
        }

        return DEFAULT_MAX_RETRY;
    }

    private int parsePositiveInt(String value) {
        if (value == null || value.isBlank()) {
            return -1;
        }

        try {
            int parsed = Integer.parseInt(value.trim());
            return parsed >= 0 ? parsed : -1;
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
}
