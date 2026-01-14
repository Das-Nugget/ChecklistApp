import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;


class ChecklistView extends JFrame {
    JButton addTaskButton = new JButton("Add Task");
    JButton addSubtaskButton = new JButton("Add Subtask");
    JButton toggleButton = new JButton("Toggle Done");

    JTree tree;
    DefaultTreeModel treeModel;
    DefaultMutableTreeNode rootNode;

    public ChecklistView() {
        setTitle("Checklist");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        rootNode = new DefaultMutableTreeNode("Tasks");
        treeModel = new DefaultTreeModel(rootNode);
        tree = new JTree(treeModel);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addTaskButton);
        buttonPanel.add(addSubtaskButton);
        buttonPanel.add(toggleButton);

        add(new JScrollPane(tree), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}


