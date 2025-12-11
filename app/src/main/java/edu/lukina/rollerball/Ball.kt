package edu.lukina.rollerball

/**
 * Created by Yelyzaveta Lukina on 11.23.2025.
 */

// Imports Android graphics classes: Canvas, Paint, Point, and PointF.
import android.graphics.*

// Defines a constant for the radius of the ball in pixels.
const val BALL_RADIUS = 80
// Defines a constant for the color of the ball as a hex integer (light purplish-blue).
const val BALL_COLOR = 0xffaaaaff

// Declares the Ball class with a constructor that takes the width and height of the drawing surface.
class Ball(private val surfaceWidth: Int, private val surfaceHeight: Int) {

    // Creates a private Paint object with anti-aliasing for drawing smooth circles.
    private var paint = Paint(Paint.ANTI_ALIAS_FLAG)
    // Creates a private Point object to store the ball's center coordinates, initialized at the top-left.
    private var center = Point(BALL_RADIUS, BALL_RADIUS)

    // Declares a public read-only computed property to get the y-coordinate of the bottom of the ball.
    val bottom
        // The getter calculates the bottom edge by adding the radius to the center's y-coordinate.
        get() = center.y + BALL_RADIUS

    // The 'init' block is run when the Ball instance is first created.
    init {
        // Sets the color of the paint object to the defined ball color.
        paint.color = BALL_COLOR.toInt()
    }

    // Defines a public function to set the center position of the ball.
    fun setCenter(x: Int, y: Int) {

        // Updates the x-coordinate of the ball's center.
        center.x = x
        // Updates the y-coordinate of the ball's center.
        center.y = y
    }

    // Defines a public function to move the ball based on a given velocity.
    fun move(velocity: PointF) {

        // Moves the ball's center by applying the velocity (inverting x and y to match sensor orientation).
        center.offset(-velocity.x.toInt(), velocity.y.toInt())

        // Checks if the ball has hit the top or bottom boundary of the surface.
        if (center.y > surfaceHeight - BALL_RADIUS) {
            // If it's past the bottom, clamp its position to the bottom edge.
            center.y = surfaceHeight - BALL_RADIUS
        } else if (center.y < BALL_RADIUS) {
            // If it's past the top, clamp its position to the top edge.
            center.y = BALL_RADIUS
        }

        // Checks if the ball has hit the left or right boundary of the surface.
        if (center.x > surfaceWidth - BALL_RADIUS) {
            // If it's past the right, clamp its position to the right edge.
            center.x = surfaceWidth - BALL_RADIUS
        } else if (center.x < BALL_RADIUS) {
            // If it's past the left, clamp its position to the left edge.
            center.x = BALL_RADIUS
        }
    }

    // Defines a public function to draw the ball on a given Canvas.
    fun draw(canvas: Canvas) {
        // Draws a circle on the canvas using the ball's center coordinates, radius, and paint style.
        canvas.drawCircle(center.x.toFloat(), center.y.toFloat(), BALL_RADIUS.toFloat(), paint)
    }

    // Defines a public function to check if the ball is intersecting with a given Wall object.
    fun intersects(wall: Wall): Boolean {

        // Finds the x-coordinate on the wall's rectangle that is closest to the ball's center.
        val nearestX = Math.max(wall.rect.left, Math.min(center.x, wall.rect.right))
        // Finds the y-coordinate on the wall's rectangle that is closest to the ball's center.
        val nearestY = Math.max(wall.rect.top, Math.min(center.y, wall.rect.bottom))

        // Calculates the horizontal distance between the ball's center and the nearest point on the wall.
        val deltaX = center.x - nearestX
        // Calculates the vertical distance between the ball's center and the nearest point on the wall.
        val deltaY = center.y - nearestY

        // Uses the Pythagorean theorem (a^2 + b^2 = c^2) to check for collision.
        // Returns true if the squared distance is less than the squared radius, indicating an overlap.
        return deltaX * deltaX + deltaY * deltaY < BALL_RADIUS * BALL_RADIUS
    }
}


