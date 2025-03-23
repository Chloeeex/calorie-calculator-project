package ui.tabs.additional;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// represent the pop up dialog with image when new food is added
public class PopUpImage {

    private static final String CAT_GIF = "./Image/IMG_6354.gif";
    private ImageIcon catGif;
    private JPanel parentComponent;

    // EFFECTS: create the pop up dialog with image and a parent component
    public PopUpImage(JPanel parentComponent) {
        this.parentComponent = parentComponent;
        catGif = new ImageIcon(CAT_GIF);
        JLabel labelHoldsCat = new JLabel(catGif);
        JOptionPane.showOptionDialog(parentComponent, labelHoldsCat, "New Food Is Added!!", JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE, null, null, null);
    }
}
