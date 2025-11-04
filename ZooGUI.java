import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class ZooGUI extends JFrame {

    public ZooGUI(Listmammals mammalsList, Listbird birdsList, Listreptile reptilesList) {
        // Set up the main frame
        this.setTitle("Zoo Management System");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 500);
        this.setLayout(new BorderLayout());

        // Panel for displaying lists of animals
        JPanel animalsPanel = new JPanel();
        animalsPanel.setLayout(new GridLayout(1, 3));

        // Create JList for Mammals and add click listener
        ArrayList<Object> mammals = mammalsList.getMammals();
        JList<Object> mammalsJList = new JList<>(mammals.toArray());
        JScrollPane mammalsScroll = new JScrollPane(mammalsJList);
        animalsPanel.add(createPanelWithLabel("Mammals", mammalsScroll));
        mammalsJList.addMouseListener(new AnimalClickListener(mammalsJList));
        ArrayList<Object> birds = birdsList.getbird();
        JList<Object> birdsJList = new JList<>(birds.toArray());
        JScrollPane birdsScroll = new JScrollPane(birdsJList);
        animalsPanel.add(createPanelWithLabel("Birds", birdsScroll));
        birdsJList.addMouseListener(new AnimalClickListener(birdsJList));
        ArrayList<Object> reptiles = reptilesList.getreptile();
        JList<Object> reptilesJList = new JList<>(reptiles.toArray());
        JScrollPane reptilesScroll = new JScrollPane(reptilesJList);
        animalsPanel.add(createPanelWithLabel("Reptiles", reptilesScroll));
        reptilesJList.addMouseListener(new AnimalClickListener(reptilesJList));
        this.add(animalsPanel, BorderLayout.CENTER);
        this.setVisible(true);
    }

    private JPanel createPanelWithLabel(String labelText, JScrollPane scrollPane) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
}