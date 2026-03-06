import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Main class that creates a window (JFrame) and listens for button clicks (ActionListener)
public class RadioButtonDemo extends JFrame implements ActionListener {
    // Declare radio buttons for each pet
    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    // Group to ensure only one radio button can be selected at a time
    private ButtonGroup group;
    // Label to display the selected pet image
    private JLabel imageLabel;

    // Constructor: sets up the window and adds components
    public RadioButtonDemo() {
        setTitle("RadioButtonDemo - Pet Selector"); // Window title
        setSize(500, 400);                          // Window size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close program when window closes
        setLayout(new FlowLayout());                // Layout manager: places items left-to-right

        // Create radio buttons with lowercase labels
        birdButton = new JRadioButton("bird");
        catButton = new JRadioButton("cat");
        dogButton = new JRadioButton("dog");
        rabbitButton = new JRadioButton("rabbit");
        pigButton = new JRadioButton("pig");

        // Group buttons so only one can be selected at a time
        group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        // Register this class as the event listener for button clicks
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        // Add buttons to the window
        add(birdButton);
        add(catButton);
        add(dogButton);
        add(rabbitButton);
        add(pigButton);

        // Create and add the label that will show images
        imageLabel = new JLabel();
        add(imageLabel);

        // Make the window visible
        setVisible(true);
    }

    // This method runs whenever a radio button is clicked
    @Override
    public void actionPerformed(ActionEvent e) {
        String pet = e.getActionCommand(); // Get which button was clicked (e.g., "dog")

        // Build the path to the image file inside src/images
        String path = "/images/" + pet + ".jpg";

        // Try to load the image from the classpath
        java.net.URL url = getClass().getResource(path);
        System.out.println("Looking for: " + path + " → " + url); // Debug printout

        if (url != null) {
            // If the image is found, create an icon and show it in the label
            ImageIcon icon = new ImageIcon(url);
            imageLabel.setIcon(icon);

            // Show a message box confirming the selection
            JOptionPane.showMessageDialog(this, "You selected: " + pet);
        } else {
            // If the image is not found, show an error message
            JOptionPane.showMessageDialog(this,
                "Image not found for: " + pet + "\nCheck file name and extension.");
        }
    }

    // Program entry point: creates the window
    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}
