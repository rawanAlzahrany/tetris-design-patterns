
// ========== COMMAND PATTERN IMPLEMENTATION START ==========

// Concrete Command - encapsulates the move right request

public class MoveRightCommand implements GameCommand {

     // Receiver is TetrisGrid
    private final TetrisGrid grid;

    public MoveRightCommand(TetrisGrid grid) {
        this.grid = grid;
    }

    @Override
    public void execute() {
        grid.moveRight(); // delegates the operation to the receiver
    }
}

// ========== COMMAND PATTERN END ==========