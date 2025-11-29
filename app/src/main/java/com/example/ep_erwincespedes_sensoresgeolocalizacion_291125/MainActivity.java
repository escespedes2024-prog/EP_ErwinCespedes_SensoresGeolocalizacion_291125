package com.example.ep_erwincespedes_sensoresgeolocalizacion_291125;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.ep_erwincespedes_sensoresgeolocalizacion_291125.R;

public class MainActivity extends AppCompatActivity implements SensorEventListener {
    private TextView tvAcelerometroEstado;
    private TextView tvAcelerometroValorx;
    private TextView tvAcelerometroValory;
    private TextView tvAcelerometroValorz;

    private SensorManager sensorManager;
    private Sensor accelerometer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvAcelerometroEstado = findViewById(R.id.tv_acelerometro_estado);
        tvAcelerometroValorx = findViewById(R.id.tv_acelerometro_valorx);
        tvAcelerometroValory = findViewById(R.id.tv_acelerometro_valory);
        tvAcelerometroValorz = findViewById(R.id.tv_acelerometro_valorz);
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        verificarSensor(accelerometer, tvAcelerometroEstado, "Acelerómetro");
    }

    private void verificarSensor(Sensor sensor, TextView estadoTextView, String nombre) {
        if (sensor != null) {
            estadoTextView.setText(nombre + ": Disponible");
        } else {
            estadoTextView.setText(nombre + ": NO Disponible");
            Toast.makeText(this, "El sensor " + nombre + " no está disponible en este dispositivo.", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        }

    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        Sensor sensor = event.sensor;

        if (sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];
            tvAcelerometroValorx.setText(String.format("X: %.2f m/s", x));
            tvAcelerometroValory.setText(String.format("Y: %.2f m/s", y));
            tvAcelerometroValorz.setText(String.format("Z: %.2f m/s", z));
        }
    }
}