
import java.awt.Container;
import java.awt.BorderLayout;

// ========== FACADE PATTERN START ==========

// Facade class for managing Tetris game operations
public class TetrisGameFacade {

    // Reference to the game component
    private final TetrisComponent game;

    // ========== 29 NOV FIX START ==========

    // OLD VERSION
    // public TetrisGameFacade(TetrisComponent game) {
    // this.game = game;
    // }

    // CORRECTED VERSION
    // The Facade creates the subsystem instead of PlayTetris
    public TetrisGameFacade(int width, int height) {
        this.game = new TetrisComponent(width, height);
    }

    // ========== 29 NOV FIX END ==========

    // Pause the game
    public void pauseGame() {
        game.pauseGame();
    }

    // Resume the game
    public void resumeGame() {
        game.resumeGame();
    }

    // Restart the game
    public void restartGame() {
        game.restartGame();
    }

    // ========== 29 NOV FIX START ==========

    // Change the block appearance through the Facade
    public void setBlockDraw(BlockDraw blockDraw) {
        game.setBlockDraw(blockDraw);
    }

    // Return keyboard focus through the Facade
    public void requestGameFocus() {
        game.requestFocusInWindow();
    }

    // Add the game to the window without exposing
    // TetrisComponent directly to PlayTetris
    public void attachGame(Container container) {
        container.add(game, BorderLayout.CENTER);
    }

    // ========== 29 NOV FIX END ==========
    // ========== FACADE PATTERN END ==========

    // ========== STRATEGY PATTERN IMPLEMENTATION START ==========

    // Change the game's difficulty strategy through the Facade
    public void setDifficultyStrategy(DifficultyStrategy strategy) {

        game.setDifficultyStrategy(strategy);
    }
    // ========== STRATEGY PATTERN IMPLEMENTATION END ==========

    public int getPoints() {
        return game.getPoints();
    }

    public boolean isGameOver() {
        return game.isGameOver();
    }

}
