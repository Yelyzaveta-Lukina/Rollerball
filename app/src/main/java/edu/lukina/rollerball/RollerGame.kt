package edu.lukina.rollerball

/**
 * Created by Yelyzaveta Lukina on 11.23.2025.
 */

// Imports Android graphics classes: Canvas, Color, Paint, PointF, and Rect.
import android.graphics.*
// Imports the Random class from Kotlin for generating random numbers.
import kotlin.random.Random

// Defines a constant for the number of walls to be created in the game.
const val NUM_WALLS = 4

// Declares the RollerGame class, which manages the main game logic and state.
class RollerGame(private val surfaceWidth: Int, private val surfaceHeight: Int) {

    // Creates a private instance of the Ball class.
    private val ball = Ball(surfaceWidth, surfaceHeight)
    // Creates a private mutable list to hold all the Wall objects in the game.
    private val wallList = mutableListOf<Wall>()
    // Creates a private Paint object with anti-aliasing, used for drawing text.
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    // Declares a private boolean flag to track if the game is over.
    private var gameOver = false

    // The 'init' block is run when the RollerGame instance is first created.
    init {
        // Sets the text size for the paint object.
        paint.textSize = 90f
        // Sets the color for the paint object to red.
        paint.color = Color.RED

        // Calculates the vertical spacing for the walls to distribute them evenly.
        val wallY = surfaceHeight / (NUM_WALLS + 1)

        // A loop to create and add the specified number of walls to the game.
        for (c in 1..NUM_WALLS) {
            // Alternates the initial direction of the walls based on whether their index is even or odd.
            val initialRight = c % 2 == 0
            // Adds a new Wall instance to the list with a random horizontal position.
            wallList.add(
                Wall(Random.nextInt(surfaceWidth), wallY * c, initialRight,
                    surfaceWidth, surfaceHeight)
            )
        }

        // Calls the function to set up the initial state for a new game.
        newGame()
    }

    // Defines a public function to start or reset the game.
    fun newGame() {
        // Resets the game over flag to false.
        gameOver = false

        // Resets the ball's position to the top center of the screen.
        ball.setCenter(surfaceWidth / 2, BALL_RADIUS + 10)

        // Iterates through each wall in the list.
        for (wall in wallList) {
            // Relocates each wall to a new random horizontal position.
            wall.relocate(Random.nextInt(surfaceWidth))
        }
    }

    // Defines a public function to update the game state for each frame.
    fun update(velocity: PointF) {
        // If the game is over, skip any updates.
        if (gameOver) return

        // Tells the ball object to move based on the current velocity.
        ball.move(velocity)
        // Iterates through each wall in the list.
        for (wall in wallList) {
            // Tells each wall object to move.
            wall.move()
        }

        // Starts a new loop to check for collisions.
        for (wall in wallList) {
            // Checks if the ball is intersecting with the current wall.
            if (ball.intersects(wall)) {
                // If there's a collision, set the game over flag to true.
                gameOver = true
            }
        }

        // Checks if the bottom of the ball has reached the bottom of the screen.
        if (ball.bottom >= surfaceHeight) {
            // If it has, set the game over flag to true (this is a win condition).
            gameOver = true
        }
    }

    // Defines a public function to draw the entire game scene on a given Canvas.
    fun draw(canvas: Canvas) {

        // Fills the entire canvas with a white background, clearing the previous frame.
        canvas.drawColor(Color.WHITE)

        // Tells the ball object to draw itself on the canvas.
        ball.draw(canvas)
        // Iterates through each wall in the list.
        for (wall in wallList) {
            // Tells each wall object to draw itself on the canvas.
            wall.draw(canvas)
        }

        // Checks if the bottom of the ball has reached the bottom of the screen.
        if (ball.bottom >= surfaceHeight) {
            // Defines the "You won!" message text.
            val text = "You won!"
            // Creates a Rect object to store the pixel dimensions of the text.
            val textBounds = Rect()
            // Calculates the bounding box of the text and stores it in textBounds.
            paint.getTextBounds(text, 0, text.length, textBounds)
            // Draws the text on the canvas, centered horizontally and vertically.
            canvas.drawText(
                text, surfaceWidth / 2f - textBounds.exactCenterX(),
                surfaceHeight / 2f - textBounds.exactCenterY(), paint
            )
        }
    }
}
