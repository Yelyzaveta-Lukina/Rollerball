package edu.lukina.rollerball

/**
 * Created by Yelyzaveta Lukina on 11.23.2025.
 */

// Imports the Context class, which provides access to application-specific resources and classes.
import android.content.Context
// Imports the AttributeSet class, which contains attributes from an XML layout file.
import android.util.AttributeSet
// Imports the SurfaceHolder interface, providing a handle to the raw screen buffer.
import android.view.SurfaceHolder
// Imports the SurfaceView class, a view that provides a dedicated drawing surface.
import android.view.SurfaceView

// Declares the RollerSurfaceView class, a custom view for the game.
class RollerSurfaceView(context: Context, attrs: AttributeSet) :
// It inherits from SurfaceView and implements the SurfaceHolder.Callback interface.
    SurfaceView(context, attrs), SurfaceHolder.Callback {

    // Declares a private, nullable property to hold a reference to the main game thread.
    private var rollerThread: RollerThread? = null

    // The 'init' block is run when the RollerSurfaceView instance is first created.
    init {
        // Registers this class as a callback for SurfaceHolder events (like creation and destruction).
        holder.addCallback(this)
    }

    // Overrides the surfaceCreated method, called immediately after the surface is first created.
    override fun surfaceCreated(holder: SurfaceHolder) {
        // Creates a new instance of the RollerThread, passing it the surface holder.
        rollerThread = RollerThread(holder)
        // Starts the game thread, which begins the game loop.
        rollerThread?.start()
    }

    // Overrides the surfaceChanged method, called immediately after any structural changes (format or size) have been made to the surface.
    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
        // This method is required by the interface, but there's nothing to do here for this app.
    }

    // Overrides the surfaceDestroyed method, called immediately before a surface is being destroyed.
    override fun surfaceDestroyed(holder: SurfaceHolder) {
        // Calls the method on the game thread to safely stop its execution.
        rollerThread?.stopThread()
    }

    // Defines a public function to pass new acceleration data from the sensor to the game thread.
    fun changeAcceleration(x: Float, y: Float) {
        // Calls the corresponding method on the rollerThread to update the ball's movement.
        rollerThread?.changeAcceleration(x, y)
    }

    // Defines a public function to simulate a "shake" event, for testing.
    fun shake() {
        // Calls the 'shake' method on the game thread to randomize the ball's velocity.
        rollerThread?.shake()
    }
}
