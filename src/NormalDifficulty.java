// ========== STRATEGY PATTERN IMPLEMENTATION START ==========

// Concrete Strategy - Normal Difficulty - linear progression
public class NormalDifficulty implements DifficultyStrategy {

    @Override
    public int getInitialDropDelay() {
        return 25;
    }

    @Override
    public int calculateDropDelay(int elapsedTicks) {
        return Math.max(3, 25 - elapsedTicks / 500); // increases the speed every 10 seconds
    }
}

// ========== STRATEGY PATTERN IMPLEMENTATION END ==========