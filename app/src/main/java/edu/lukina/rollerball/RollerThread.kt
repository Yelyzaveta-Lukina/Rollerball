package edu.lukina.rollerball

/**
 * Created by Yelyzaveta Lukina on 11.23.2025.
 */

// Imports the SurfaceHolder interface, providing a handle to the raw screen buffer for drawing.
import android.view.SurfaceHolder
// Imports the PointF class, which holds two float coordinates, used here for velocity.
import android.graphics.PointF

// Declares the RollerThread class, which inherits from Thread to run the game loop in the background.
class RollerThread(private val surfaceHolder: SurfaceHolder) : Thread() {

    // Declares a private property to hold the instance of the RollerGame logic controller.
    private var rollerGame: RollerGame
    // Declares a private boolean flag to control the execution of the game loop.
    private var threadRunning = false
    // Creates a private PointF object to store the current x and y velocity of the ball.
    private val velocity = PointF()

    // The 'init' block is run when the RollerThread instance is first created.
    init {
        // Sets the flag to true, indicating that the thread's game loop should run.
        threadRunning = true

        // Locks the canvas to get its properties and initialize the game state.
        val canvas = surfaceHolder.lockCanvas()
        // Creates a new RollerGame instance, passing the width and height of the drawing surface.
        rollerGame = RollerGame(canvas.width, canvas.height)
        // Unlocks the canvas, posting the changes (in this case, nothing was drawn).
        surfaceHolder.unlockCanvasAndPost(canvas)
    }

    // Overrides the run method, which contains the code that will be executed in the background thread.
    override fun run() {
        // A loop that continues as long as the 'threadRunning' flag is true. This is the main game loop.
        while (threadRunning) {
            // Locks the entire Surface's canvas to get a Canvas object for drawing.
            val canvas = surfaceHolder.lockCanvas()
            // Safely unwraps the nullable canvas with a 'let' block.
            canvas?.let {
                // Tells the game logic to update the ball's position based on the current velocity.
                rollerGame.update(velocity)
                // Tells the game logic to draw the current state (the ball) onto the provided canvas.
                rollerGame.draw(canvas)
                // Unlocks the canvas and posts the new drawing to the screen.
                surfaceHolder.unlockCanvasAndPost(it)
            }
        }
    }

    // Defines a public function to update the velocity based on accelerometer sensor data.
    fun changeAcceleration(xForce: Float, yForce: Float) {
        // Sets the horizontal velocity component based on the x-axis force.
        velocity.x = xForce
        // Sets the vertical velocity component based on the y-axis force.
        velocity.y = yForce
    }

    // Defines a public function to stop the game loop safely.
    fun stopThread() {
        // Sets the flag to false, which will cause the 'while' loop in the 'run' method to terminate.
        threadRunning = false
    }

    // Defines a public function to handle a "shake" event.
    fun shake() {
        // Tells the game logic to start a new game, which will randomize the ball's velocity.
        rollerGame.newGame()
    }
}
