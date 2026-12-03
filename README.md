# CandleFlow

## Screenshots

<p>
  <a href="https://github.com/user-attachments/assets/c643f321-f500-4814-a485-4e6ca5cad1d4"><img width="140" alt="CandleFlow screenshot 1" src="https://github.com/user-attachments/assets/c643f321-f500-4814-a485-4e6ca5cad1d4"></a>
  <a href="https://github.com/user-attachments/assets/96c34a4d-3ac1-42e2-b061-9e412eeb3fa1"><img width="140" alt="CandleFlow screenshot 2" src="https://github.com/user-attachments/assets/96c34a4d-3ac1-42e2-b061-9e412eeb3fa1"></a>
  <a href="https://github.com/user-attachments/assets/68f84827-7b2c-4775-b371-6606d96489f4"><img width="140" alt="CandleFlow screenshot 3" src="https://github.com/user-attachments/assets/68f84827-7b2c-4775-b371-6606d96489f4"></a>
  <a href="https://github.com/user-attachments/assets/5da986ef-55a0-4c0c-ab5f-a63ff1412828"><img width="140" alt="CandleFlow screenshot 4" src="https://github.com/user-attachments/assets/5da986ef-55a0-4c0c-ab5f-a63ff1412828"></a>
  <a href="https://github.com/user-attachments/assets/172a48b6-92c5-4f78-99ab-fc3cafb0a966"><img width="140" alt="CandleFlow screenshot 5" src="https://github.com/user-attachments/assets/172a48b6-92c5-4f78-99ab-fc3cafb0a966"></a>
  <a href="https://github.com/user-attachments/assets/c2db31d7-8517-4376-ad9f-c3ecd0152619"><img width="140" alt="CandleFlow screenshot 6" src="https://github.com/user-attachments/assets/c2db31d7-8517-4376-ad9f-c3ecd0152619"></a>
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
