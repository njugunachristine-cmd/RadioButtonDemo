import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.net.URL; // Added for explicit URL handling

public class RadioButtonDemo extends JFrame implements ActionListener {

    // 1. Declare components
    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private JLabel pictureLabel;
    private final String BIRD = "Bird";
    private final String CAT = "Cat";
    private final String DOG = "Dog";
    private final String RABBIT = "Rabbit";
    private final String PIG = "Pig";

    public RadioButtonDemo() {
        // Set up the frame
        super("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // 2. Create the Radio Buttons and Group
        birdButton = new JRadioButton(BIRD);
        catButton = new JRadioButton(CAT);
        dogButton = new JRadioButton(DOG);
        rabbitButton = new JRadioButton(RABBIT);
        pigButton = new JRadioButton(PIG);
        
        ButtonGroup group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);
        
        // 3. Add Action Listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);
        
        // 4. Create the image display label and set initial state
        pictureLabel = new JLabel();
        pictureLabel.setHorizontalAlignment(JLabel.CENTER);
        
        pigButton.setSelected(true);
        updatePicture(PIG); // Load the initial pig image
        
        // 5. Create the layout
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        
        contentPane.add(radioPanel, BorderLayout.WEST);
        contentPane.add(pictureLabel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    // 6. Action Listener Implementation (The pop-up message is here)
    @Override
    public void actionPerformed(ActionEvent e) {
        String petName = ((JRadioButton) e.getSource()).getText();
        
        // A. Update the picture
        updatePicture(petName);
        
        // B. Display the selection using a message box (POP-UP)
        JOptionPane.showMessageDialog(this, 
            "You have selected: " + petName, 
            "Pet Selection", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    // 🌟 7. UPDATED Helper method to load image, trying .jpg then .jpeg
    private void updatePicture(String petName) {
        
        // The base path (assumes the /resources/images/ structure)
        String basePath = "/resources/images/" + petName;
        
        // 1. Try loading with .jpg extension
        URL imageUrl = getClass().getResource(basePath + ".jpg");
        
        // 2. If .jpg is not found, try loading with .jpeg extension
        if (imageUrl == null) {
            imageUrl = getClass().getResource(basePath + ".jpeg");
        }
        
        // 3. Process the result
        if (imageUrl != null) {
            try {
                ImageIcon icon = new ImageIcon(imageUrl);
                
                if (icon.getIconWidth() > 0) {
                    pictureLabel.setIcon(icon);
                    pictureLabel.setText(null); // Clear any error text
                    pack(); 
                } else {
                     System.err.println("Image found but content empty for: " + petName);
                     pictureLabel.setText("Image content error: " + petName);
                     pictureLabel.setIcon(null);
                     pack();
                }
            } catch (Exception e) {
                 System.err.println("Error creating ImageIcon: " + e.getMessage());
                 pictureLabel.setText("Image error: " + petName);
                 pictureLabel.setIcon(null);
                 pack();
            }

        } else {
             // Handle case where neither .jpg nor .jpeg was found
             System.err.println("Image not found for: " + petName + " (tried .jpg and .jpeg)");
             pictureLabel.setText("Image file missing (.jpg or .jpeg)");
             pictureLabel.setIcon(null);
             pack();
        }
    }

    // 8. Main method to run the application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RadioButtonDemo().setVisible(true);
        });
    }
}