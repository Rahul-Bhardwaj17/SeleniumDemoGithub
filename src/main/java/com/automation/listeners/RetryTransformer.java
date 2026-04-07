package com.automation.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.ITestAnnotation;

public class RetryTransformer implements IAnnotationTransformer {

    @Override
    public void transform(
            ITestAnnotation annotation,
            Class testClass,
            Constructor testConstructor,
            Method testMethod) {
        Class<? extends IRetryAnalyzer> existingRetry = annotation.getRetryAnalyzerClass();
        if (existingRetry == null || isDefaultDisabledRetry(existingRetry)) {
            annotation.setRetryAnalyzer(RetryAnalyzer.class);
        }
    }

    private boolean isDefaultDisabledRetry(Class<? extends IRetryAnalyzer> retryClass) {
        return "org.testng.internal.annotations.DisabledRetryAnalyzer".equals(retryClass.getName());
    }
}
