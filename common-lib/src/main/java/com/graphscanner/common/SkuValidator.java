package com.graphscanner.common;

import java.util.regex.Pattern;

public final class SkuValidator {

    private static final Pattern SKU_PATTERN = Pattern.compile("^[A-Z]{3}-\\d{4,8}$");

    private SkuValidator() {
    }

    public static boolean isValid(String sku) {
        return sku != null && SKU_PATTERN.matcher(sku).matches();
    }
}
