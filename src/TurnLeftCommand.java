
// ========== COMMAND PATTERN IMPLEMENTATION START ==========

// Concrete Command - encapsulates the rotate left request

public class TurnLeftCommand implements GameCommand {

    // Receiver is TetrisGrid
    private final TetrisGrid grid;

    public TurnLeftCommand(TetrisGrid grid) {
        this.grid = grid;
    }

    @Override
    public void execute() {
        grid.turnLeft(); // delegates the operation to the receiver
    }
}

// ========== COMMAND PATTERN END ==========