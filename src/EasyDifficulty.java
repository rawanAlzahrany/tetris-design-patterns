// ========== STRATEGY PATTERN IMPLEMENTATION START ==========

// Concrete Strategy - Easy Difficulty - constant speed
public class EasyDifficulty implements DifficultyStrategy {

    @Override
    public int getInitialDropDelay() {
        return 35;
    }

    @Override
    public int calculateDropDelay(int elapsedTicks) {
        return 35;
    }
}

// ========== STRATEGY PATTERN IMPLEMENTATION END ==========