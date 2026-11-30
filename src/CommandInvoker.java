
// ========== COMMAND PATTERN IMPLEMENTATION START ==========

// Invoker is  responsible for executing commands only

public class CommandInvoker {

    public void executeCommand(GameCommand command){ // receives any object implementing 
                                                     //  the Command interface
        command.execute(); 
// executes any command without knowing its concrete type
    }
}

// ========== COMMAND PATTERN END ==========