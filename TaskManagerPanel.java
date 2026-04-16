import javax.swing.*;
import java.awt.*;

class TaskManagerPanel extends JPanel {
    DefaultListModel<String> listModel;
    JList<String> taskList;
    JTextField taskInput;

    public TaskManagerPanel() {
        setLayout(new BorderLayout());
        
        JLabel header = new JLabel("My Tasks", SwingConstants.CENTER);
        add(header, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        listModel.addElement("Sample Task 1 - Push to GitHub");
        
        taskList = new JList<>(listModel);
        add(new JScrollPane(taskList), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        taskInput = new JTextField(15);
        JButton addBtn = new JButton("Add");
        JButton delBtn = new JButton("Delete");

        addBtn.addActionListener(e -> {
            String text = taskInput.getText();
            if(!text.trim().isEmpty()) {
                listModel.addElement(text);
                taskInput.setText("");
            }
        });

        delBtn.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if(index != -1) {
                listModel.remove(index);
            }
        });

        bottomPanel.add(taskInput);
        bottomPanel.add(addBtn);
        bottomPanel.add(delBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}