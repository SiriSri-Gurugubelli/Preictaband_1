        package com.example.seizuremonitor;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.Button;
import android.widget.TextView;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.ProgressBar;
import androidx.core.app.ActivityCompat;
import java.util.UUID;
import java.util.ArrayList;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AlertDialog;
import android.widget.Button;
import android.widget.LinearLayout;
import android.os.CountDownTimer;
import android.os.Build;
import android.os.VibrationEffect;
import android.util.Log;
import android.widget.Toast;
import android.graphics.Typeface;
import com.google.android.material.bottomnavigation.BottomNavigationView;
public class MainActivity extends AppCompatActivity {
    private ArrayList<Float> hrHistory = new ArrayList<>();
    private ArrayList<String> eventHistory = new ArrayList<>();
    private LineChart hrChart;
    private AlertDialog emergencyDialog;
    private CountDownTimer countDownTimer;
    private TextView countdownText;
    private boolean emergencyPopupShowing = false;
    private boolean emergencyHandled = false;
    private ProgressBar riskBar;
    private TextView riskText;
    private int seizureCount = 0;
    private TextView dailySummary;
    private TextView caretakerStatus;
    private static final String CARETAKER_NUMBER = "9398031448";
    TextView hrText;
    TextView statusText;
    TextView connectionText;
    TextView statusMessage;
    TextView historyText;
    TextView lastUpdateText;
    Button connectButton;

    Vibrator vibrator;

    BluetoothAdapter bluetoothAdapter;
    BluetoothLeScanner bluetoothLeScanner;
    BluetoothGatt bluetoothGatt;

    private final String DEVICE_NAME = "ESP32_Seizure_Device";

    private final UUID SERVICE_UUID =
            UUID.fromString("12345678-1234-1234-1234-123456789abc");

    private final UUID CHARACTERISTIC_UUID =
            UUID.fromString("abcdefab-1234-5678-1234-56789abcdef0");

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        hrText = findViewById(R.id.hrText);
        statusText = findViewById(R.id.statusText);
        dailySummary = findViewById(R.id.dailySummary);
        riskText = findViewById(R.id.riskText);
        riskBar = findViewById(R.id.riskBar);
        caretakerStatus = findViewById(R.id.caretakerStatus);

        statusText.setText("WAITING FOR DATA");
        statusText = findViewById(R.id.statusText);
        connectButton = findViewById(R.id.connectButton);

        connectionText = findViewById(R.id.connectionText);
        statusMessage = findViewById(R.id.statusMessage);
        historyText = findViewById(R.id.historyText);
        lastUpdateText = findViewById(R.id.lastUpdateText);

        vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
        hrChart = findViewById(R.id.hrChart);
        // Temporary test
        connectButton.setOnLongClickListener(v -> {
            showEmergencyPopup();

            return true;
        });


        BluetoothManager bluetoothManager =
                (BluetoothManager) getSystemService(BLUETOOTH_SERVICE);

        bluetoothAdapter = bluetoothManager.getAdapter();

        bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();

        connectButton.setOnClickListener(v -> startBLEScan());
    }
    private void updateHeartRateChart() {

        ArrayList<Entry> entries = new ArrayList<>();

        for (int i = 0; i < hrHistory.size(); i++) {

            entries.add(new Entry(i, hrHistory.get(i)));

        }

        LineDataSet dataSet = new LineDataSet(entries, "Heart Rate");

        dataSet.setLineWidth(3f);
        dataSet.setCircleRadius(5f);
        dataSet.setDrawValues(false);

        LineData lineData = new LineData(dataSet);

        hrChart.setData(lineData);

        hrChart.getDescription().setEnabled(false);

        hrChart.invalidate();
    }
    private void updateDailySummary() {

        float averageHR = 0;

        if (!hrHistory.isEmpty()) {

            float sum = 0;

            for (float hr : hrHistory) {
                sum += hr;
            }

            averageHR = sum / hrHistory.size();
        }

        String risk;

        if (seizureCount == 0) {

            risk = "LOW RISK";

        } else if (seizureCount == 1) {

            risk = "MEDIUM RISK";

        } else {

            risk = "HIGH RISK";

        }

        dailySummary.setText(
                "Average HR : " + Math.round(averageHR) + " BPM\n\n" +
                        "Seizures Today : " + seizureCount + "\n\n" +
                        "Current Status : " + risk
        );
    }
    private void updateRiskMeter() {

        if (seizureCount == 0) {

            riskBar.setProgress(20);

            riskText.setText("🟢 LOW RISK");

            riskText.setTextColor(Color.parseColor("#22C55E"));

        }
        else if (seizureCount == 1) {

            riskBar.setProgress(60);

            riskText.setText("🟡 MEDIUM RISK");

            riskText.setTextColor(Color.parseColor("#F59E0B"));

        }
        else {

            riskBar.setProgress(100);

            riskText.setText("🔴 HIGH RISK");

            riskText.setTextColor(Color.RED);

        }
    }

    private void addHistory(String event) {

        if (eventHistory.size() >= 10) {
            eventHistory.remove(0);   // Remove oldest event
        }

        eventHistory.add(event);

        StringBuilder sb = new StringBuilder();

        // Show newest event first
        for (int i = eventHistory.size() - 1; i >= 0; i--) {
            sb.append("• ");
            sb.append(eventHistory.get(i));
            sb.append("\n");
        }

        historyText.setText(sb.toString());
    }
    private void callCaretaker() {

        Intent intent = new Intent(Intent.ACTION_CALL);

        intent.setData(Uri.parse("tel:" + CARETAKER_NUMBER));

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CALL_PHONE},
                    101);

            return;
        }

        startActivity(intent);
    }
    // =====================================================
    // START BLE SCAN
    // =====================================================
    private void showEmergencyPopup() {
        statusText.setText("POPUP CALLED");
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 50, 60, 50);

        TextView title = new TextView(this);
        title.setText("⚠️ EMERGENCY ALERT");
        title.setTextSize(22);
        title.setTypeface(null, android.graphics.Typeface.BOLD);

        TextView message = new TextView(this);
        message.setText("\nSeizure detected!\n\nCalling caretaker in");
        message.setTextSize(18);

        countdownText = new TextView(this);
        countdownText.setText("15");
        countdownText.setTextSize(40);
        countdownText.setTypeface(null, android.graphics.Typeface.BOLD);

        Button cancelButton = new Button(this);
        cancelButton.setText("Cancel");

        layout.addView(title);
        layout.addView(message);
        layout.addView(countdownText);
        layout.addView(cancelButton);

        builder.setView(layout);

        emergencyDialog = builder.create();
        emergencyDialog.setCancelable(false);
        emergencyDialog.show();

        countDownTimer = new CountDownTimer(15000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

                countdownText.setText(String.valueOf(millisUntilFinished / 1000));

            }

            @Override
            public void onFinish() {

                emergencyDialog.dismiss();
                vibrator.cancel();
                // Step 3:
                caretakerStatus.setText(
                        "📞 Calling Caretaker..."
                );
                callCaretaker();
                caretakerStatus.setText(
                        "✅ Caretaker Called Successfully"
                );
                emergencyPopupShowing = false;
            }

        };

        countDownTimer.start();

        cancelButton.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.cancel();
            }
            vibrator.cancel();
            countDownTimer.cancel();

            emergencyDialog.dismiss();
            caretakerStatus.setText(
                    "❌ Alert Cancelled\n\n" +
                            "Caretaker Not Called"
            );

            emergencyPopupShowing = false;
        });

    }
    private void startBLEScan() {

        connectionText.setText("Scanning BLE...");

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.BLUETOOTH_SCAN)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.BLUETOOTH_SCAN,
                            Manifest.permission.BLUETOOTH_CONNECT,
                            Manifest.permission.ACCESS_FINE_LOCATION
                    },
                    1
            );

            return;
        }

        bluetoothLeScanner.startScan(scanCallback);
    }

    // =====================================================
    // SCAN CALLBACK
    // =====================================================

    private final ScanCallback scanCallback = new ScanCallback() {

        @Override
        public void onScanResult(int callbackType, ScanResult result) {

            BluetoothDevice device = result.getDevice();

            String deviceName = device.getName();

            if (deviceName != null &&
                    deviceName.equals(DEVICE_NAME)) {

                bluetoothLeScanner.stopScan(scanCallback);

                runOnUiThread(() ->
                        connectionText.setText("Connecting...")
                );

                if (ActivityCompat.checkSelfPermission(
                        MainActivity.this,
                        Manifest.permission.BLUETOOTH_CONNECT)
                        != PackageManager.PERMISSION_GRANTED) {
                    return;
                }

                bluetoothGatt =
                        device.connectGatt(
                                MainActivity.this,
                                false,
                                gattCallback
                        );
            }
        }
    };

    // =====================================================
    // GATT CALLBACK
    // =====================================================

    private final BluetoothGattCallback gattCallback =
            new BluetoothGattCallback() {

                // =========================================
                // CONNECTION STATE
                // =========================================

                @Override
                public void onConnectionStateChange(
                        BluetoothGatt gatt,
                        int status,
                        int newState
                ) {

                    if (newState ==
                            BluetoothProfile.STATE_CONNECTED) {

                        runOnUiThread(() -> {
                            connectionText.setText("Connected");
                            connectionText.setTextColor(Color.GREEN);
                        } );

                        if (ActivityCompat.checkSelfPermission(
                                MainActivity.this,
                                Manifest.permission.BLUETOOTH_CONNECT)
                                != PackageManager.PERMISSION_GRANTED) {
                            return;
                        }

                        gatt.discoverServices();

                    } else if (newState ==
                            BluetoothProfile.STATE_DISCONNECTED) {

                        runOnUiThread(() -> {
                            connectionText.setText("Disconnected");
                            connectionText.setTextColor(Color.RED);
                        }   );
                    }
                }

                // =========================================
                // SERVICES DISCOVERED
                // =========================================

                @Override
                public void onServicesDiscovered(
                        BluetoothGatt gatt,
                        int status
                ) {

                    BluetoothGattService service =
                            gatt.getService(SERVICE_UUID);

                    if (service == null) return;

                    BluetoothGattCharacteristic characteristic =
                            service.getCharacteristic(
                                    CHARACTERISTIC_UUID
                            );

                    if (characteristic == null) return;

                    if (ActivityCompat.checkSelfPermission(
                            MainActivity.this,
                            Manifest.permission.BLUETOOTH_CONNECT)
                            != PackageManager.PERMISSION_GRANTED) {
                        return;
                    }

                    gatt.setCharacteristicNotification(
                            characteristic,
                            true
                    );

                    BluetoothGattDescriptor descriptor =
                            characteristic.getDescriptor(
                                    UUID.fromString(
                                            "00002902-0000-1000-8000-00805f9b34fb"
                                    )
                            );

                    if (descriptor != null) {

                        descriptor.setValue(
                                BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
                        );

                        gatt.writeDescriptor(descriptor);
                    }
                }

                // =========================================
                // BLE DATA RECEIVED
                // =========================================

                @Override
                public void onCharacteristicChanged(
                        BluetoothGatt gatt,
                        BluetoothGattCharacteristic characteristic
                ) {

                    String receivedData =
                            new String(characteristic.getValue()).trim();
                    runOnUiThread(() -> {
                        java.text.SimpleDateFormat sdf =
                                new java.text.SimpleDateFormat(
                                        "HH:mm:ss",
                                        java.util.Locale.getDefault()
                                );

                        String currentTime =
                                sdf.format(new java.util.Date());

                        lastUpdateText.setText(currentTime);

                        // DEBUG
              //         statusText.setText(
                //              receivedData.replace(",PRED:", "\n\nPRED:")
                  //    );

                        statusText.setText(receivedData);

                        String prediction = "";

                        int predStart = receivedData.indexOf("PRED:");

                        if (predStart != -1) {

                            prediction = receivedData.substring(predStart + 5).trim();

                            if (prediction.startsWith("AB")) {


                                if (!emergencyHandled) {

                                    emergencyHandled = true;

                                    seizureCount++;
                                    updateRiskMeter();
                                    updateDailySummary();
                                    statusText.setText("🚨 SEIZURE DETECTED");
                                    statusText.setTextColor(Color.RED);

                                    statusMessage.setText("Immediate Attention Required");

                                    // Update Caretaker Alert Card
                                    caretakerStatus.setText(
                                            "⚠️ Emergency Detected\n\n" +
                                                    "Countdown Started\n\n" +
                                                    currentTime
                                    );

                                    addHistory(currentTime + "  🚨 Seizure Detected");

                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

                                        VibrationEffect effect = VibrationEffect.createWaveform(
                                                new long[]{0, 700, 500},   // Wait, Vibrate, Pause
                                                0                          // Repeat forever
                                        );

                                        vibrator.vibrate(effect);

                                    } else {

                                        vibrator.vibrate(new long[]{0, 700, 500}, 0);

                                    }

                                    showEmergencyPopup();
                                }
                            }
                            else if (prediction.startsWith("N")) {
                                    emergencyHandled = false;
                                updateRiskMeter();

                                statusText.setText("🟢 NORMAL");
                                statusText.setTextColor(Color.parseColor("#22C55E"));

                                statusMessage.setText("Monitoring Patient");

                                addHistory(currentTime + "  🟢 Normal");
                            }
                        }

                        if (receivedData.contains("HR:")) {

                            int start = receivedData.indexOf("HR:");

                            int end = receivedData.indexOf(",");
                            if (end > start) {

                                String hr =
                                        receivedData.substring(start + 3, end);

                                hrText.setText(hr + " BPM");

                                // Weekly history

                                float hrValue = Float.parseFloat(hr);

                                if (hrHistory.size() >= 7) {

                                    hrHistory.remove(0);

                                }

                                hrHistory.add(hrValue);

                                updateDailySummary();

                                updateHeartRateChart();
                            }
                        }
                        });

                }

            };
}
