package com.testmu.walkthrough.base;

/** TestMu AI credentials come from the environment. Never hard-code them, never commit them. */
public final class Credentials {

    private Credentials() {
    }

    public static String username() {
        return require("LT_USERNAME");
    }

    public static String accessKey() {
        return require("LT_ACCESS_KEY");
    }

    private static String require(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Environment variable " + name + " is not set");
        }
        return value;
    }
}
