package com.dvo.taxcalc.api.error;

import java.util.Map;

public class UnknownCity extends ApiException {

    private final static String REASON = "Unknown city for tax rule";

    public UnknownCity(String cityName) {
        super(REASON, Map.of("cityName", cityName));
    }
}
