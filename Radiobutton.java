import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

public class Radiobutton extends JFrame implements ActionListener {

    JRadioButton birdBtn, catBtn, dogBtn, rabbitBtn, pigBtn;
    ButtonGroup group;
    JLabel imageLabel;

    // Put your 5 pet images in a folder called "images" inside your project
    // Name them: bird.png, cat.png, dog.png, rabbit.png, pig.png
    String[] pets = {"Bird", "Cat", "Dog", "Rabbit", "Pig"};

    public Radiobutton() {
        setTitle("Radiobutton");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Left Panel for Radio Buttons
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        group = new ButtonGroup();

        birdBtn = new JRadioButton("Bird");
        catBtn = new JRadioButton("Cat");
        dogBtn = new JRadioButton("Dog");
        rabbitBtn = new JRadioButton("Rabbit");
        pigBtn = new JRadioButton("Pig");

        JRadioButton[] buttons = {birdBtn, catBtn, dogBtn, rabbitBtn, pigBtn};

        for (JRadioButton btn : buttons) {
            btn.addActionListener(this);
            group.add(btn);
            radioPanel.add(btn);
        }

        // Set default selection = Pig, like your screenshot
        pigBtn.setSelected(true);

        // Right Panel for Image
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        updateImage("Pig"); // load pig first

        add(radioPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String pet = e.getActionCommand();
        updateImage(pet);
        // Show message box with selection
        JOptionPane.showMessageDialog(this, "You selected: " + pet, "Pet Selected", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateImage(String petName) {
        String path = "/images/" + petName.toLowerCase() + ".png";
        URL imgURL = getClass().getResource(path);
        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            // Scale image to fit
            Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(img));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText(petName + " image not found");
        }
    }

    public static void main(String[] args) {
        // Run on EDT
        SwingUtilities.invokeLater(() -> new Radiobutton());
    }
}