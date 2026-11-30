

// ========== COMMAND PATTERN IMPLEMENTATION START =========

// Concrete Command - encapsulates the move left request

public class MoveLeftCommand implements GameCommand {

    // Receiver is TetrisGrid
    private final TetrisGrid grid;

    public MoveLeftCommand(TetrisGrid grid) {
        this.grid = grid;
    }

    @Override
    public void execute() {
        grid.moveLeft(); // delegates the operation to the receiver
    }
}

// ========== COMMAND PATTERN END ==========