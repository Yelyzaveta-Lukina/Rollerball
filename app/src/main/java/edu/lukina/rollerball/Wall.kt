package edu.lukina.rollerball

/**
 * Created by Yelyzaveta Lukina on 11.23.2025.
 */

// Imports Android graphics classes: Canvas, Paint, and Rect.
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect

// Defines a constant for the speed (in pixels per update) at which the wall moves horizontally.
const val WALL_SPEED = 10
// Defines a constant for the color of the wall as a hex integer (dark gray).
const val WALL_COLOR = -0x5501

// Declares the Wall class with a constructor that takes its initial position, direction, and surface dimensions.
class Wall(var x: Int, var y: Int, initialDirectionRight: Boolean,
    // Stores the width of the drawing surface to handle boundary checks.
           private var surfaceWidth: Int, surfaceHeight: Int) {

    // Declares a public 'rect' property to hold the dimensions and position of the wall.
    var rect: Rect
    // Declares a private property to store the distance and direction the wall moves each frame.
    private var moveDistance = 0
    // Creates a private Paint object with anti-aliasing for drawing the wall.
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    // The 'init' block is run when the Wall instance is first created.
    init {
        // Calculates the wall's width as one-sixth of the surface width.
        val width = surfaceWidth / 6
        // Calculates the wall's height as one-twentieth of the surface height.
        val height = surfaceHeight / 20

        // Clamps the initial x-coordinate to ensure the wall fits completely on the surface horizontally.
        x = Math.min(x, surfaceWidth - width)
        // Clamps the initial y-coordinate to ensure the wall fits completely on the surface vertically.
        y = Math.min(y, surfaceHeight - height)

        // Creates the wall's Rect object based on its calculated location and dimensions.
        rect = Rect(x, y, x + width, y + height)

        // Determines the movement speed and direction based on the initial direction flag.
        moveDistance = if (initialDirectionRight) WALL_SPEED else -WALL_SPEED

        // Sets the color of the paint object to the defined wall color.
        paint.color = WALL_COLOR
    }

    // Defines a public function to relocate the wall to a new horizontal position.
    fun relocate(xDistance: Int) {

        // Clamps the new x-coordinate to ensure the wall still fits within the surface width.
        val x = Math.min(xDistance, surfaceWidth - rect.width())
        // Moves the rectangle to the new (x, y) coordinates, keeping its original height.
        rect.offsetTo(x, rect.top)
    }

    // Defines a public function to handle the wall's continuous movement.
    fun move() {

        // Moves the rectangle horizontally by the 'moveDistance' amount.
        rect.offset(moveDistance, 0)

        // Checks if the wall has hit the right edge of the surface.
        if (rect.right > surfaceWidth) {
            // If so, clamp its position to the right edge.
            rect.offsetTo(surfaceWidth - rect.width(), rect.top)
            // Reverses the movement direction.
            moveDistance *= -1
            // Checks if the wall has hit the left edge of the surface.
        } else if (rect.left < 0) {
            // If so, clamp its position to the left edge.
            rect.offsetTo(0, rect.top)
            // Reverses the movement direction.
            moveDistance *= -1
        }
    }

    // Defines a public function to draw the wall on a given Canvas.
    fun draw(canvas: Canvas) {
        // Draws the wall's rectangle on the canvas using its defined paint style.
        canvas.drawRect(rect, paint)
    }
}
