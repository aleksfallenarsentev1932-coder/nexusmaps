package com.example.nexus

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.webkit.GeolocationPermissions
import android.webkit.WebSettings
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import android.Manifest
import android.content.pm.PackageManager

class MoscowActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private var currentZoom = 13

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_moscow)

        webView = findViewById(R.id.webview)

        setupWebView()
        loadOpenStreetMap()

    }

    private fun setupWebView() {
        val settings = webView.settings


        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true


        settings.setGeolocationEnabled(true)


        settings.setSupportZoom(true)
        settings.builtInZoomControls = true
        settings.displayZoomControls = false


        settings.cacheMode = WebSettings.LOAD_DEFAULT

        webView.webViewClient = WebViewClient()
        webView.webChromeClient = object : WebChromeClient() {
            override fun onGeolocationPermissionsShowPrompt(
                origin: String,
                callback: GeolocationPermissions.Callback
            ) {

                callback.invoke(origin, true, false)
            }
        }
    }

    private fun loadOpenStreetMap() {

        val lat = 55.7558
        val lon = 37.6176


        val html = """
        <!DOCTYPE html>
        <html>
        <head>
            <meta charset="utf-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css"/>
            <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
            <style>
                body { margin:0; padding:0; }
                #map { height:100vh; width:100vw; }
            </style>
        </head>
        <body>
            <div id="map"></div>
            <script>
                var map = L.map('map').setView([$lat, $lon], $currentZoom);
                
                // Добавляем слой OpenStreetMap
                L.tileLayer('https://tile.openstreetmap.org/{z}/{x}/{y}.png', {
                    attribution: '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a>',
                    maxZoom: 19
                }).addTo(map);
                
                // Добавляем маркер
                var marker = L.marker([$lat, $lon]).addTo(map);
                marker.bindPopup("<b>Москва</b><br>Столица России").openPopup();
                
                // Функции для управления из Android
                window.zoomIn = function() {
                    map.zoomIn();
                    return map.getZoom();
                };
                
                window.zoomOut = function() {
                    map.zoomOut();
                    return map.getZoom();
                };
                
                window.setLocation = function(lat, lon) {
                    map.setView([lat, lon], map.getZoom());
                };
                
                // Определение местоположения пользователя
                if (navigator.geolocation) {
                    navigator.geolocation.getCurrentPosition(function(position) {
                        var userLat = position.coords.latitude;
                        var userLon = position.coords.longitude;
                        L.marker([userLat, userLon])
                            .addTo(map)
                            .bindPopup("Вы здесь!")
                            .openPopup();
                    });
                }
            </script>
        </body>
        </html>
        """

        webView.loadDataWithBaseURL(
            "https://openstreetmap.org",
            html,
            "text/html",
            "UTF-8",
            null
        )
    }



    private fun checkLocationPermission(): Boolean {
        return if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            true
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )
            false
        }
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}