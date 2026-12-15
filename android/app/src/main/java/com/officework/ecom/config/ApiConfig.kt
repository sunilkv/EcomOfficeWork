package com.officework.ecom.config

object ApiConfig {
    // Use 10.0.2.2 for the host machine from the Android emulator.
    // Replace with the server's LAN IP or domain for a physical device/deployment.
    const val DOMAIN_URL = "10.0.2.2"
    // Keep the trailing slash. Update the scheme/port if the server uses HTTPS or another port.
    const val BASE_URL = "http://$DOMAIN_URL:3000/api/"
}
