
import javax.swing.*;
import java.awt.*;

public class PlayTetris extends JFrame {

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
        TetrisGameFacade gameFacade =
                new TetrisGameFacade(10, 20);

        // ========== 29 NOV FIX END ==========

        // ========== FACADE END ==========


        // ========== DECORATOR START ==========

        // Theme selection panel
        JPanel themePanel =
                new JPanel(new FlowLayout(FlowLayout.CENTER));

        themePanel.add(new JLabel("Block Theme:"));

        JComboBox<String> themeSelector =
                new JComboBox<>(new String[]{
                    "Original", "Pastel", "Neon"
                });

        themeSelector.addActionListener(event -> {

            // Start with the original block appearance
            BlockDraw blockDraw = new BasicBlockDraw();

            String selected =
                (String) themeSelector.getSelectedItem();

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
        JPanel difficultyPanel =
                new JPanel(new FlowLayout(FlowLayout.CENTER));

        difficultyPanel.add(new JLabel("Difficulty:"));

        JComboBox<String> difficultySelector =
                new JComboBox<>(new String[]{
                    "Easy", "Normal", "Hard"
                });

        // Normal difficulty is selected by default
        difficultySelector.setSelectedItem("Normal");

        difficultySelector.addActionListener(event -> {

            String selected =
                (String) difficultySelector.getSelectedItem();

            // Client selects the concrete strategy
            // declare a reference to the strategy interface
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

        // Combine the theme and difficulty panels
        JPanel settingsPanel =
                new JPanel(new GridLayout(2, 1));

        settingsPanel.add(themePanel);
        settingsPanel.add(difficultyPanel);

        add(settingsPanel, BorderLayout.NORTH);

        // ========== STRATEGY PATTERN IMPLEMENTATION END ==========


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

        resumeButton.addActionListener(
                event -> gameFacade.resumeGame());

        restartButton.addActionListener(
                event -> gameFacade.restartGame());

        // Place the buttons below the game
        add(controlPanel, BorderLayout.SOUTH);

        // ========== FACADE END ==========


        // Original window setup
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center the window
        setLocationRelativeTo(null);
        setVisible(true);


        // ========== 29 NOV FIX START ==========

        // OLD VERSION
        // SwingUtilities.invokeLater(
        //     () -> game.requestFocusInWindow());

        // CORRECTED VERSION
        // Return keyboard focus through the Facade
        SwingUtilities.invokeLater(
            () -> gameFacade.requestGameFocus());

        // ========== 29 NOV FIX END ==========
    }

    public static void main(String[] args) {

        // Original main method - unchanged
        new PlayTetris();
    }
}
