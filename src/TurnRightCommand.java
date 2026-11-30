
// ========== COMMAND PATTERN IMPLEMENTATION START ==========

// Concrete Command - encapsulates the turn right request

public class TurnRightCommand implements GameCommand {

    // Receiver is TetrisGrid
    private final TetrisGrid grid;

    public TurnRightCommand(TetrisGrid grid) {
        this.grid = grid;
    }

    @Override
    public void execute() {
        grid.turnRight(); // delegates the operation to the receiver
    }
}

// ========== COMMAND PATTERN END ==========