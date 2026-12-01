
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

// REFACTORED VERSION
public class TetrisComponent extends JComponent
        implements KeyListener {

    // OLD VERSION - Hardcoded difficulty
    // public static final int DROP_DELAY_DECRESE_SPEED = 500;
    // public static final int MIN_DROP_DELAY = 3;

    private final TetrisGrid grid;


    // ========== COMMAND PATTERN IMPLEMENTATION START ==========

    // Invoker
    private final CommandInvoker invoker;

    // Command references using the common interface GameCommand
    private final GameCommand moveLeftCommand;
    private final GameCommand moveRightCommand;
    private final GameCommand moveDownCommand;
    private final GameCommand turnLeftCommand;
    private final GameCommand turnRightCommand;

    // ========== COMMAND PATTERN END ==========


    // REFACTORED VERSION - Swing Timer
    private final Timer gameTimer;


    // ========== STRATEGY PATTERN IMPLEMENTATION START ==========

    // Context maintains a reference to the Strategy interface
    // Normal difficulty is selected by default
    private DifficultyStrategy difficultyStrategy =
            new NormalDifficulty();

    private int dropDelay =
            difficultyStrategy.getInitialDropDelay();

    private int delay = 0;

    // Counts the elapsed game timer ticks
    private int elapsedTicks = 0;

    // ========== STRATEGY PATTERN IMPLEMENTATION END ==========


    // ========== FACADE START ==========

    // Tracks whether the game is paused
    private boolean paused = false;

    // ========== FACADE END ==========


    public TetrisComponent(int width, int height) {

        super();

        grid = new TetrisGrid(width, height);


        // ========== COMMAND PATTERN IMPLEMENTATION START ==========

        // Client creates the invoker
        invoker = new CommandInvoker();

        // Client creates concrete commands and assigns the receiver
        moveLeftCommand = new MoveLeftCommand(grid);
        moveRightCommand = new MoveRightCommand(grid);
        moveDownCommand = new MoveDownCommand(grid);
        turnLeftCommand = new TurnLeftCommand(grid);
        turnRightCommand = new TurnRightCommand(grid);

        // ========== COMMAND PATTERN END ==========


        setPreferredSize(new Dimension(
            grid.getGraphicsWidth(),
            grid.getGraphicsHeight()));

        addKeyListener(this);
        setFocusable(true);

        // Create the first block immediately
        grid.update();

        gameTimer = new Timer(20, event -> {
            updateGame();
            repaint();
        });

        gameTimer.start();
    }


    // ========== STRATEGY PATTERN IMPLEMENTATION START ==========

    // Allows the difficulty strategy to change at runtime
    public void setDifficultyStrategy(DifficultyStrategy strategy) {

        this.difficultyStrategy = strategy;

        resetDropTiming();
    }

    // Reset falling speed according to the selected strategy
    private void resetDropTiming() {

        dropDelay = difficultyStrategy.getInitialDropDelay();
        delay = 0;
        elapsedTicks = 0;
    }

    // ========== STRATEGY PATTERN IMPLEMENTATION END ==========


    // ========== DECORATOR START ==========

    // Change the block appearance
    public void setBlockDraw(BlockDraw blockDraw) {

        grid.setBlockDraw(blockDraw);
        repaint();
    }

    // ========== DECORATOR END ==========


    // ========== FACADE START ==========

    // Pause the game
    public void pauseGame() {

        if (!paused) {
            gameTimer.stop();
            paused = true;
        }
    }

    // Resume the paused game
    public void resumeGame() {

        if (paused) {
            gameTimer.start();
            paused = false;
        }

        requestFocusInWindow();
    }

    // Restart the game
    public void restartGame() {

        // Stop the current game
        gameTimer.stop();


        // ========== STRATEGY PATTERN IMPLEMENTATION START ==========

        // Reset speed using the currently selected strategy
        resetDropTiming();

        // ========== STRATEGY PATTERN IMPLEMENTATION END ==========


        // Reset the board and score
        grid.resetGame();

        // Create the first block
        grid.update();

        // Start the new game
        paused = false;
        gameTimer.start();

        repaint();
        requestFocusInWindow();
    }

    // ========== FACADE END ==========


    // REFACTORED VERSION - paintComponent()
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        grid.draw(g);
    }


    // REFACTORED VERSION - updateGame()
    private void updateGame() {

        // ========== STRATEGY PATTERN IMPLEMENTATION START ==========

        // Count the elapsed game ticks
        elapsedTicks++;

        // Context delegates the falling-speed algorithm
        // to the currently selected strategy
        dropDelay =
                difficultyStrategy.calculateDropDelay(elapsedTicks);

        // ========== STRATEGY PATTERN IMPLEMENTATION END ==========


        // Existing game movement logic
        delay = (delay + 1) % dropDelay;

        if (delay == 0)
            grid.moveDown();

        grid.update();
    }


    @Override
    public void keyPressed(KeyEvent ke) {


        // ========== FACADE START ==========

        // Prevent block movement while paused
        if (paused) {
            return;
        }

        // ========== FACADE END ==========


        // ========== COMMAND PATTERN IMPLEMENTATION START ==========

        // OLD VERSION - direct calls to the receiver

        /*
        if (ke.getKeyCode() == KeyEvent.VK_LEFT)
            grid.moveLeft();
        */

        // NEW VERSION - requests are executed through the invoker
        // Client selects the command based on keyboard input

        if (ke.getKeyCode() == KeyEvent.VK_LEFT)
            invoker.executeCommand(moveLeftCommand);

        else if (ke.getKeyCode() == KeyEvent.VK_RIGHT)
            invoker.executeCommand(moveRightCommand);

        else if (ke.getKeyCode() == KeyEvent.VK_DOWN)
            invoker.executeCommand(moveDownCommand);

        else if (ke.getKeyCode() == KeyEvent.VK_UP)
            invoker.executeCommand(turnRightCommand);

        else if (ke.getKeyCode() == KeyEvent.VK_COMMA)
            invoker.executeCommand(turnLeftCommand);

        else if (ke.getKeyCode() == KeyEvent.VK_PERIOD)
            invoker.executeCommand(turnRightCommand);

        // ========== COMMAND PATTERN END ==========


        // REFACTORED VERSION
        // Refresh immediately after keyboard movement
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent ke) {
    }

    @Override
    public void keyTyped(KeyEvent ke) {
    }

    public int getPoints() {
    return grid.getPoints();
}

public boolean isGameOver() {
    return grid.isGameOver();
}
}
