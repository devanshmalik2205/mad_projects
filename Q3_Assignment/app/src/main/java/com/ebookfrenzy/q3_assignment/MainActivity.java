package com.ebookfrenzy.q3_assignment;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ebookfrenzy.q3_assignment.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private ActivityMainBinding binding;
    private SensorManager sensorManager;
    private Sensor accelerometerSensor;
    private Sensor proximitySensor;
    private Sensor lightSensor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize SensorManager
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        if (sensorManager != null) {
            // Get default sensors for the required types
            accelerometerSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);
            lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
        }

        // Handle cases where a sensor might not be available on the hardware
        if (accelerometerSensor == null) {
            binding.tvAccelerometer.setText("Accelerometer:\nNot available on this device");
        }
        if (proximitySensor == null) {
            binding.tvProximity.setText("Proximity:\nNot available on this device");
        }
        if (lightSensor == null) {
            binding.tvLight.setText("Light:\nNot available on this device");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Register listeners when the activity is active
        if (accelerometerSensor != null) {
            sensorManager.registerListener(this, accelerometerSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
        if (proximitySensor != null) {
            sensorManager.registerListener(this, proximitySensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
        if (lightSensor != null) {
            sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Unregister listeners when the activity is paused to prevent battery drain
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        // Identify which sensor triggered the event and update UI with respective units
        int sensorType = event.sensor.getType();

        if (sensorType == Sensor.TYPE_ACCELEROMETER) {
            // Accelerometer unit is meters per second squared (m/s²)
            String accData = String.format("Accelerometer:\nX: %.2f m/s²\nY: %.2f m/s²\nZ: %.2f m/s²",
                    event.values[0], event.values[1], event.values[2]);
            binding.tvAccelerometer.setText(accData);

        } else if (sensorType == Sensor.TYPE_PROXIMITY) {
            // Proximity unit is centimeters (cm)
            String proxData = String.format("Proximity:\n%.1f cm", event.values[0]);
            binding.tvProximity.setText(proxData);

        } else if (sensorType == Sensor.TYPE_LIGHT) {
            // Light unit is lux (lx)
            String lightData = String.format("Light:\n%.1f lx", event.values[0]);
            binding.tvLight.setText(lightData);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Not required for this specific task, but must be implemented due to the interface
    }
}