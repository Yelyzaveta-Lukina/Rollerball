package edu.lukina.rollerball

/**
 * Created by Yelyzaveta Lukina on 11.23.2025.
 */

// Imports the Sensor class, which represents a hardware sensor on the device.
import android.hardware.Sensor
// Imports the SensorEvent class, which provides data from a sensor.
import android.hardware.SensorEvent
// Imports the SensorEventListener interface for receiving sensor event notifications.
import android.hardware.SensorEventListener
// Imports the SensorManager class for accessing and managing device sensors.
import android.hardware.SensorManager
// Imports the Bundle class, used for passing data and saving instance state.
import android.os.Bundle
// Imports AppCompatActivity, a base class for activities using support library features.
import androidx.appcompat.app.AppCompatActivity

// Declares the MainActivity class, inheriting from AppCompatActivity and implementing SensorEventListener.
class MainActivity : AppCompatActivity(), SensorEventListener  {

    // Declares a private, late-initialized property to hold the system's SensorManager.
    private lateinit var sensorManager: SensorManager
    // Declares a private, nullable property to hold a reference to the accelerometer sensor.
    private var accelerometer: Sensor? = null
    // Declares a private, late-initialized property to hold the custom SurfaceView for drawing.
    private lateinit var surfaceView: RollerSurfaceView

    // Overrides the onCreate method, which is called when the activity is first created.
    override fun onCreate(savedInstanceState: Bundle?) {
        // Calls the superclass's implementation of onCreate.
        super.onCreate(savedInstanceState)
        // Sets the user interface layout for this activity from the specified XML file.
        setContentView(R.layout.activity_main)

        // Gets a reference to the SensorManager system service.
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        // Gets the default accelerometer sensor from the device, if it exists.
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        // Finds and assigns the custom RollerSurfaceView from the layout.
        surfaceView = findViewById(R.id.roller_surface)

        // Sets a click listener on the surface view for testing purposes, especially in an emulator.
        surfaceView.setOnClickListener {
            // When clicked, calls the 'shake' method on the surface view to simulate a shake.
            surfaceView.shake()
        }
    }

    // Overrides the onResume method, which is called when the activity becomes visible to the user.
    override fun onResume() {
        // Calls the superclass's implementation of onResume.
        super.onResume()
        // Registers this class as a listener for accelerometer events with a normal update delay.
        sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL)
    }

    // Overrides the onPause method, which is called when the activity is no longer in the foreground.
    override fun onPause() {
        // Calls the superclass's implementation of onPause.
        super.onPause()
        // Unregisters the sensor listener to save battery when the app is paused.
        sensorManager.unregisterListener(this, accelerometer)
    }

    // Overrides the onSensorChanged method, called when new sensor data is available.
    override fun onSensorChanged(event: SensorEvent) {

        // Gets the accelerometer value for the x-axis from the event data.
        val x: Float = event.values[0]
        // Gets the accelerometer value for the y-axis from the event data.
        val y: Float = event.values[1]
        // The z-axis value is available but not used in this implementation.
        val z: Float = event.values[2]

        // Passes the x and y acceleration values to the surface view to move the ball.
        surfaceView.changeAcceleration(x, y)
    }

    // Overrides the onAccuracyChanged method, called when a sensor's accuracy changes.
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // This method is required by the interface, but there's nothing to do here for this app.
    }
}
