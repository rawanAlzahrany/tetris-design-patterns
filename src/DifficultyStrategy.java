// ========== STRATEGY PATTERN IMPLEMENTATION START ==========

// Strategy Interface
public interface DifficultyStrategy {

    //Determines the initial falling speed when the game starts or restarts.
    int getInitialDropDelay();

    //Calculates the falling speed as the game progresses.
    int calculateDropDelay(int elapsedTicks);

}

// ========== STRATEGY PATTERN IMPLEMENTATION END ==========