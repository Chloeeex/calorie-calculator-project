package ui.tabs.additional;

import java.awt.Color;
import java.awt.Component;

import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListCellRenderer;

import model.Food;

// the panel that displays food that mets specification
public class PanelToDisplayFilteredFood extends JPanel {
    private JList<PanelToDisplayFoodInfo> listOfFood;
    private DefaultListModel<PanelToDisplayFoodInfo> listModel;

    // create a new PanelToDisplayFilteredFood with an empty list of elements
    public PanelToDisplayFilteredFood() {
        listModel = new DefaultListModel<>();
        listOfFood = new JList<>(listModel);
        listOfFood.setCellRenderer(new ListCellRenderer<PanelToDisplayFoodInfo>() {
            @Override
            public Component getListCellRendererComponent(JList<? extends PanelToDisplayFoodInfo> list,
                    PanelToDisplayFoodInfo value, int index, boolean isSelected, boolean cellHasFocus) {
                return value;
            }
        });
        listOfFood.setVisibleRowCount(2);
        JScrollPane listJScrollPane = new JScrollPane(listOfFood);
        add(listJScrollPane);
    }

    // MODIFIES: this
    // EFFECTS: add new panel to display food into this
    public void addNewElement(Food food) {
        listModel.addElement(new PanelToDisplayFoodInfo(food));
    }
}
