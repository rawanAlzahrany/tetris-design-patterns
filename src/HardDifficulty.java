// ========== STRATEGY PATTERN IMPLEMENTATION START ==========

// Concrete Strategy - Hard Difficulty - quadratic progression
public class HardDifficulty implements DifficultyStrategy {

    @Override
    public int getInitialDropDelay() {
        return 15;
    }

    @Override
    public int calculateDropDelay(int elapsedTicks) {

        int level = Math.min(4, elapsedTicks / 1500);

        return Math.max(2, 15 - level * level);
    }
}

// ========== STRATEGY PATTERN IMPLEMENTATION END ==========