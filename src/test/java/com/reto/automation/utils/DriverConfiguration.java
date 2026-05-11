package com.reto.automation.utils;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverConfiguration {

    public static void configureDriver() {

        WebDriverManager.chromedriver().setup();

    }
}