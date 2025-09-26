import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class mainframe extends JFrame {
    private final Font mainFont = new Font("Segoe print", Font.BOLD, 18);
    private JTextField tfFirstName, tfLastName,tfAge;
    private JLabel lbWelcome;

    public mainframe() {
        initialize();
    }

    private void initialize() {
        // Form Panel
        JLabel lbFirstName = new JLabel("First Name");
        lbFirstName.setFont(mainFont);

        tfFirstName = new JTextField();
        tfFirstName.setFont(mainFont);

        JLabel lbLastName = new JLabel("Last Name");
        lbLastName.setFont(mainFont);

        tfLastName = new JTextField();
        tfLastName.setFont(mainFont);



        JLabel lbAge = new JLabel("Age");
        lbAge.setFont(mainFont);

        tfAge = new JTextField();
        tfAge.setFont(mainFont);





        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 1, 5, 5));
        formPanel.setOpaque(false);

        formPanel.add(lbFirstName);
        formPanel.add(tfFirstName);

        formPanel.add(lbLastName);
        formPanel.add(tfLastName); // Corrected: changed from tffirstName to tfLastName

        formPanel.add(lbAge);
        formPanel.add(tfAge);


        // Welcome Label
        lbWelcome = new JLabel();
        lbWelcome.setFont(mainFont);
        lbWelcome.setHorizontalAlignment(SwingConstants.CENTER);

        // Buttons Panel
        JButton btnOK = new JButton("OK");
        btnOK.setFont(mainFont);
        btnOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String firstName = tfFirstName.getText();
                String lastName = tfLastName.getText();
                String ageString = tfAge.getText();

                try {
                    int age = Integer.parseInt(ageString);  // Convert the String to an int
                    
                    // Call the static method from your DatabaseConnection class
                    DatabaseConnection.saveData(firstName, lastName, age);
                    

                    lbWelcome.setText("Hello " + firstName + " " + lastName + " (Age: " + age + ")");
                } catch (NumberFormatException ex) {
                    
                    // Handle the error if the user enters non-numeric text for age
                    lbWelcome.setText("Error: Please enter a valid number for age.");
                    System.err.println("Invalid age format: " + ageString);
                }
            }
        });

        JButton btnClear = new JButton("Clear");
        btnClear.setFont(mainFont);
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tfFirstName.setText("");
                tfLastName.setText("");
                tfAge.setText("");
                lbWelcome.setText("");
            }
        });

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(1, 2, 5, 5));
        buttonsPanel.setOpaque(false);
        buttonsPanel.add(btnOK);
        buttonsPanel.add(btnClear);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(128, 128, 255));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(lbWelcome, BorderLayout.CENTER);
        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setTitle("WELCOME");
        setSize(500, 600);
        setMinimumSize(new Dimension(300, 400));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(mainframe::new);
    }
}