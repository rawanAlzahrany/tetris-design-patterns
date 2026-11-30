
// ========== COMMAND PATTERN IMPLEMENTATION START ==========

// Concrete Command - encapsulates the move down request

public class MoveDownCommand implements GameCommand {

   // Receiver is TetrisGrid
    private final TetrisGrid grid;

    public MoveDownCommand(TetrisGrid grid) {
        this.grid = grid;
    }

    @Override
    public void execute() {
        grid.moveDown(); // delegates the operation to the receiver
    }
}

// ========== COMMAND PATTERN END ==========