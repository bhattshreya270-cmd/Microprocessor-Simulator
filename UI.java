import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class UI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Microprocessor Simulator");
        frame.setSize(800, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("Microprocessor Simulator", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        frame.add(title, BorderLayout.NORTH);

        JTextArea inputArea = new JTextArea();
        inputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        inputArea.setBorder(BorderFactory.createTitledBorder("Enter Instructions"));

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setBorder(BorderFactory.createTitledBorder("Output"));

        JPanel regPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        regPanel.setBorder(BorderFactory.createTitledBorder("Registers"));

        JTextField regA = new JTextField();
        JTextField regB = new JTextField();
        JTextField regHL = new JTextField();

        regA.setEditable(false);
        regB.setEditable(false);
        regHL.setEditable(false);

        regA.setBackground(Color.BLACK);
        regA.setForeground(Color.GREEN);

        regB.setBackground(Color.BLACK);
        regB.setForeground(Color.GREEN);

        regHL.setBackground(Color.BLACK);
        regHL.setForeground(Color.GREEN);

        regPanel.add(new JLabel("Register A:"));
        regPanel.add(regA);
        regPanel.add(new JLabel("Register B:"));
        regPanel.add(regB);
        regPanel.add(new JLabel("Register HL:"));
        regPanel.add(regHL);

        JPanel memPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        memPanel.setBorder(BorderFactory.createTitledBorder("Input Memory Values (Decimal or HEX)"));

        JTextField mem1 = new JTextField();
        JTextField mem2 = new JTextField();

        memPanel.add(new JLabel("Memory[2500]:"));
        memPanel.add(mem1);
        memPanel.add(new JLabel("Memory[2501]:"));
        memPanel.add(mem2);

        JPanel btnPanel = new JPanel();

        JButton runBtn = new JButton("Run");
        JButton clearBtn = new JButton("Clear");

        btnPanel.add(runBtn);
        btnPanel.add(clearBtn);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(new JScrollPane(inputArea), BorderLayout.NORTH);
        centerPanel.add(regPanel, BorderLayout.CENTER);
        centerPanel.add(memPanel, BorderLayout.WEST);
        centerPanel.add(btnPanel, BorderLayout.SOUTH);

        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        runBtn.addActionListener(e -> {

            CPU cpu = new CPU();

            try {
                String text = inputArea.getText();
                String[] lines = text.split("\n");

                List<String> program = new ArrayList<>();
                for (String line : lines) {
                    if (!line.trim().isEmpty()) {
                        program.add(line.trim());
                    }
                }

                int val1 = parseInput(mem1.getText());
                int val2 = parseInput(mem2.getText());

                cpu.memory.write(0x2500, val1);
                cpu.memory.write(0x2501, val2);

                InstructionSet.execute(program, cpu);

                regA.setText(Integer.toHexString(cpu.reg.A).toUpperCase());
                regB.setText(Integer.toHexString(cpu.reg.B).toUpperCase());
                regHL.setText(Integer.toHexString(cpu.reg.HL).toUpperCase());

                outputArea.setText("Execution Completed\n");
                outputArea.append("Memory[2502] = " +
                        Integer.toHexString(cpu.memory.read(0x2502)).toUpperCase());

            } catch (Exception ex) {
                outputArea.setText("Error: Enter valid decimal or hex values!");
            }
        });

        clearBtn.addActionListener(e -> {
            inputArea.setText("");
            outputArea.setText("");
            regA.setText("");
            regB.setText("");
            regHL.setText("");
            mem1.setText("");
            mem2.setText("");
        });

        frame.setVisible(true);
    }

    private static int parseInput(String input) {
        input = input.trim().toUpperCase();

        if (input.matches(".*[A-F].*")) {
            return Integer.parseInt(input, 16);
        } else {
            return Integer.parseInt(input);
        }
    }
}