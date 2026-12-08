import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {
    private final SortedList list = new SortedList();
    private final JTextField input = new JTextField(20);
    private final JTextArea output = new JTextArea(22, 55);

    public SortedListGUI() {
        super("Lab 10 - Sorted List");

        JButton addButton = new JButton("Add");
        JButton searchButton = new JButton("Search");

        JPanel controls = new JPanel();

        controls.add(new JLabel("Enter string:"));
        controls.add(input);
        controls.add(addButton);
        controls.add(searchButton);

        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        add(controls, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        addButton.addActionListener(e -> addString());
        searchButton.addActionListener(e -> searchString());

        getRootPane().setDefaultButton(addButton);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void addString() {
        String value = input.getText().trim();
        if (value.isEmpty()) return;
        int index = list.add(value);

        output.append("Added: " + value + " at index " + index + "\n");
        output.append("List: " + list + "\n\n");
        input.setText("");
        input.requestFocusInWindow();
    }

    private void searchString() {
        String value = input.getText().trim();
        if (value.isEmpty()) return;

        int index = list.binarySearch(value);

        if (index >= 0) {
            output.append("Found: " + list.get(index) + " at index " + index + "\n");
        } else {
            int position = -(index + 1);
            output.append("Not found: " + value + "; would be at index " + position + "\n");
        }

        output.append("List: " + list + "\n\n");
        input.setText("");
        input.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> new SortedListGUI().setVisible(true)
        );
    }
}