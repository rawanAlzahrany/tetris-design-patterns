

// ========== COMMAND PATTERN IMPLEMENTATION START ==========


// operation for all movement commands

public interface GameCommand {

    void execute(); // every concrete command 
                    // implements execute()
}

// ========== COMMAND PATTERN END ==========