package com.dvo.taxcalc.api.error;

import java.util.Map;

public class UnknownTaxRule extends ApiException {

    private final static String REASON = "Unknown tax rule";

    public UnknownTaxRule(Map<String, String> details) {
        super(REASON, details);
    }
}
