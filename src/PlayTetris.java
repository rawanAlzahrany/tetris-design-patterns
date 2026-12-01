
import javax.swing.*;
import java.awt.*;

public class PlayTetris extends JFrame {

    // ========== UI IMPROVEMENT START ==========

    // Prevent the Game Over popup from appearing repeatedly
    private boolean gameOverShown = false;

    // ========== UI IMPROVEMENT END ==========

    public PlayTetris() {

        super("Tetris - Design Patterns");

        // OLD VERSION - original window layout
        // getContentPane().setLayout(new FlowLayout());
        // add(new TetrisComponent(10,20));

        getContentPane().setLayout(new BorderLayout());

        // ========== FACADE START ==========

        // ========== 29 NOV FIX START ==========

        // OLD VERSION
        // TetrisComponent game = new TetrisComponent(10, 20);
        // TetrisGameFacade gameFacade = new TetrisGameFacade(game);

        // CORRECTED VERSION
        // Create only the Facade, not the subsystem
        TetrisGameFacade gameFacade = new TetrisGameFacade(10, 20);

        // ========== 29 NOV FIX END ==========

        // ========== FACADE END ==========


        // ========== UI IMPROVEMENT START ==========

        // Display points outside the game board
        JLabel scoreLabel = new JLabel("Points: 0");

        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel infoPanel =
                new JPanel(new FlowLayout(FlowLayout.CENTER));

        infoPanel.add(scoreLabel);

        // ========== UI IMPROVEMENT END ==========


        // ========== DECORATOR START ==========

        // Theme selection panel
        JPanel themePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        themePanel.add(new JLabel("Block Theme:"));

        JComboBox<String> themeSelector = new JComboBox<>(new String[] {
                "Original", "Pastel", "Neon"
        });

        themeSelector.addActionListener(event -> {

            // Start with the original block appearance
            BlockDraw blockDraw = new BasicBlockDraw();

            String selected = (String) themeSelector.getSelectedItem();

            // Apply the selected decorator
            if ("Pastel".equals(selected)) {

                blockDraw = new PastelThemeDecorator(blockDraw);

            } else if ("Neon".equals(selected)) {

                blockDraw = new NeonThemeDecorator(blockDraw);
            }

            // ========== 29 NOV FIX START ==========

            // OLD VERSION
            // game.setBlockDraw(blockDraw);
            // game.requestFocusInWindow();

            // CORRECTED VERSION
            // Update the game appearance through the Facade
            gameFacade.setBlockDraw(blockDraw);
            gameFacade.requestGameFocus();

            // ========== 29 NOV FIX END ==========
        });

        themePanel.add(themeSelector);

        // OLD VERSION
        // add(themePanel, BorderLayout.NORTH);

        // ========== DECORATOR END ==========


        // ========== STRATEGY PATTERN IMPLEMENTATION START ==========

        // Difficulty selection panel
        JPanel difficultyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        difficultyPanel.add(new JLabel("Difficulty:"));

        JComboBox<String> difficultySelector = new JComboBox<>(new String[] {
                "Easy", "Normal", "Hard"
        });

        // Normal difficulty is selected by default
        difficultySelector.setSelectedItem("Normal");

        difficultySelector.addActionListener(event -> {

            String selected = (String) difficultySelector.getSelectedItem();

            // Client selects the concrete strategy
            // Declare a reference to the strategy interface
            DifficultyStrategy strategy;

            if ("Easy".equals(selected)) {

                strategy = new EasyDifficulty();

            } else if ("Hard".equals(selected)) {

                strategy = new HardDifficulty();

            } else {

                strategy = new NormalDifficulty();
            }

            // Change the active strategy through the Facade
            gameFacade.setDifficultyStrategy(strategy);

            // Return keyboard focus to the game
            gameFacade.requestGameFocus();
        });

        difficultyPanel.add(difficultySelector);

        // ========== STRATEGY PATTERN IMPLEMENTATION END ==========


        // ========== UI IMPROVEMENT START ==========

        // Combine theme, difficulty and score panels
        JPanel settingsPanel = new JPanel(new GridLayout(3, 1));

        settingsPanel.add(themePanel);
        settingsPanel.add(difficultyPanel);
        settingsPanel.add(infoPanel);

        add(settingsPanel, BorderLayout.NORTH);

        // ========== UI IMPROVEMENT END ==========


        // ========== FACADE START ==========

        // ========== 29 NOV FIX START ==========

        // OLD VERSION
        // add(game, BorderLayout.CENTER);

        // CORRECTED VERSION
        // Add the game through the Facade
        gameFacade.attachGame(getContentPane());

        // ========== 29 NOV FIX END ==========

        // Panel for game control buttons
        JPanel controlPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER));

        // Create the buttons
        JButton pauseButton = new JButton("Pause");
        JButton resumeButton = new JButton("Resume");
        JButton restartButton = new JButton("Restart");

        // Add buttons to the panel
        controlPanel.add(pauseButton);
        controlPanel.add(resumeButton);
        controlPanel.add(restartButton);

        // Connect buttons to the Facade Pattern
        pauseButton.addActionListener(
                event -> gameFacade.pauseGame());


        // ========== UI IMPROVEMENT START ==========

        // Prevent resuming after losing
        resumeButton.addActionListener(event -> {

            if (!gameFacade.isGameOver()) {
                gameFacade.resumeGame();
            }
        });

        // Restart the game and reset the popup state
        restartButton.addActionListener(event -> {

            gameOverShown = false;

            gameFacade.restartGame();

            scoreLabel.setText("Points: " + gameFacade.getPoints());

            resumeButton.setEnabled(true);
            pauseButton.setEnabled(true);
        });

        // ========== UI IMPROVEMENT END ==========


        // Place the buttons below the game
        add(controlPanel, BorderLayout.SOUTH);

        // ========== FACADE END ==========


        // Original window setup
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center the window
        setLocationRelativeTo(null);
        setVisible(true);


        // ========== UI IMPROVEMENT START ==========

        // Update the score and check for Game Over
        Timer uiTimer = new Timer(100, event -> {

            scoreLabel.setText("Points: " + gameFacade.getPoints());

            if (gameFacade.isGameOver() && !gameOverShown) {

                // Prevent repeated popups
                gameOverShown = true;

                // Stop the game through the Facade
                gameFacade.pauseGame();

                // Disable controls until the player restarts
                pauseButton.setEnabled(false);
                resumeButton.setEnabled(false);

                // Display the final score
                JOptionPane.showMessageDialog(
                        this,
                        "You Lose!\nFinal Score: " + gameFacade.getPoints(),
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        uiTimer.start();

        // ========== UI IMPROVEMENT END ==========


        // ========== 29 NOV FIX START ==========

        // OLD VERSION
        // SwingUtilities.invokeLater(
        // () -> game.requestFocusInWindow());

        // CORRECTED VERSION
        // Return keyboard focus through the Facade
        SwingUtilities.invokeLater(
                () -> gameFacade.requestGameFocus());

        // ========== 29 NOV FIX END ==========
    }

    public static void main(String[] args) {

        // Launch the Swing interface on the event dispatch thread
        SwingUtilities.invokeLater(() -> new PlayTetris());
    }
}
