# CandleFlow

## Screenshots

<p>
  <a href="https://github.com/user-attachments/assets/1662a8e3-c84a-4742-8e52-ec9820c976a5"><img width="140" alt="CandleFlow screenshot 1" src="https://github.com/user-attachments/assets/1662a8e3-c84a-4742-8e52-ec9820c976a5"></a>
  <a href="https://github.com/user-attachments/assets/5bfb494b-55fd-4faf-81c8-0ed30ebcf521"><img width="140" alt="CandleFlow screenshot 2" src="https://github.com/user-attachments/assets/5bfb494b-55fd-4faf-81c8-0ed30ebcf521"></a>
  <a href="https://github.com/user-attachments/assets/26761a33-546f-48c4-b04f-6b4b0353b400"><img width="140" alt="CandleFlow screenshot 3" src="https://github.com/user-attachments/assets/26761a33-546f-48c4-b04f-6b4b0353b400"></a>
  <a href="https://github.com/user-attachments/assets/e412e6c9-2e06-4812-9d02-804f838e6b5b"><img width="140" alt="CandleFlow screenshot 4" src="https://github.com/user-attachments/assets/e412e6c9-2e06-4812-9d02-804f838e6b5b"></a>
  <a href="https://github.com/user-attachments/assets/676af91e-22ed-44c0-a5a8-f97718a3eb10"><img width="140" alt="CandleFlow screenshot 5" src="https://github.com/user-attachments/assets/676af91e-22ed-44c0-a5a8-f97718a3eb10"></a>
</p>

CandleFlow is a native Android paper trading app for BTC/USD. A new wallet starts with **$10,000 USD and 0 BTC**. All orders are simulated on the device with virtual funds.

## What it does

- **Market** loads historical candlesticks from Binance REST and receives live BTC prices over WebSocket. It uses Binance's public `BTCUSDT` market data and displays the quote currency as USD. No API key is required.
- **Trading** uses the live quote available at confirmation to simulate a buy or sell. Room saves the wallet update and trade record together in one local transaction.
- **Portfolio** calculates total value as `USD balance + BTC balance × latest BTC price`. Room persists the balances across restarts. The app recalculates the live valuation when a quote is available.
- **Activity** shows the locally stored trade history, newest first. Trade history is available offline.

The app uses Kotlin, Jetpack Compose and Material 3, Hilt, Room, Ktor with OkHttp, and Vico for charts.

## Build and run

Use Android Studio with **Android SDK 37.1** and **JDK 25** for Gradle. Run the app on an Android 7.0 (API 24) or newer device or emulator.

Open the project root in Android Studio, sync Gradle, select the `app` run configuration, and press **Run**. To build and install from the terminal with a device or emulator connected:

```sh
./gradlew :app:assembleDebug
```

The assessment APK belongs in the repository's root `dist/` directory. If you're building from source, use the Gradle output path above.

## Endpoints used
```
wss://stream.binance.com:9443/ws/btcusdt@ticker
https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1h
```

## Network troubleshooting

Internet access is needed for the chart and live prices. When the app detects a loss of its live feed, trading is paused. Saved trades remain on the device.

Corporate Wi-Fi or a VPN may inspect TLS traffic to `stream.binance.com:443`. Android can reject the certificate chain with `CertPathValidatorException: Trust anchor for certification path not found`. If live prices fail on a corporate network, try the same APK on a mobile hotspot or another network. Certificate validation stays enabled.
