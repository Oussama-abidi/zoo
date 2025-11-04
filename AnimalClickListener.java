import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class AnimalClickListener extends MouseAdapter {
    private JList<Object> list;

    public AnimalClickListener(JList<Object> list) {
        this.list = list;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) { 
            Object selectedAnimal = list.getSelectedValue();
            if (selectedAnimal != null) {
                Animal animal = (Animal) selectedAnimal;
                animal.sleep();  
                animal.eat();   
                StringBuilder details = new StringBuilder();
                details.append("<html>");
                details.append("Animal Details:<br>");
                details.append("Name: " + animal.getName() + "<br>");
                details.append("Age: " + animal.getAge() + "<br>");
                details.append("ID: " + animal.getAnimalID() + "<br>");
                String s=animal.sleep();
                details.append(s+"<br>");
                String ae=animal.eat();
                details.append(ae+"<br>");
                String m=animal.makesound();
                details.append(m);
                details.append("</html>");
                 JTextArea textArea = new JTextArea(details.toString());
                textArea.setEditable(false);
                textArea.setLineWrap(true);  
                textArea.setWrapStyleWord(true);
                JOptionPane.showMessageDialog(null, details.toString(), "Animal Details", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}
