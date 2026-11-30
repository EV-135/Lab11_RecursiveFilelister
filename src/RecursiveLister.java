import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea fileDisplay;
    private JButton startButton;
    private JButton quitButton;

    public RecursiveLister() {

        setTitle("Recursive File Lister");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel(
                "Recursive File Lister",
                SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        fileDisplay = new JTextArea();
        fileDisplay.setEditable(false);
        fileDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        fileDisplay.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(fileDisplay);

        startButton = new JButton("Start");
        quitButton = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        startButton.addActionListener(e -> chooseDirectory());

        quitButton.addActionListener(e -> System.exit(0));
    }

    private void chooseDirectory() {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        chooser.setDialogTitle("Select a Directory");

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedDirectory = chooser.getSelectedFile();

            fileDisplay.setText("");

            fileDisplay.append(
                    "Directory: " + selectedDirectory.getAbsolutePath()
                            + "\n\n"
            );

            listFiles(selectedDirectory, 0);
        }
    }

    private void listFiles(File directory, int depth) {

        File[] files = directory.listFiles();

        if (files == null) {
            fileDisplay.append(
                    "Unable to access: " + directory.getAbsolutePath() + "\n"
            );
            return;
        }

        for (File file : files) {

            for (int i = 0; i < depth; i++) {
                fileDisplay.append("    ");
            }

            if (file.isDirectory()) {

                fileDisplay.append("[DIR] " + file.getName() + "\n");

                listFiles(file, depth + 1);

            } else {

                fileDisplay.append("[FILE] " + file.getName() + "\n");
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            RecursiveLister application = new RecursiveLister();
            application.setVisible(true);
        });
    }
}
