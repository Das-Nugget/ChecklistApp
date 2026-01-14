import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;

class ChecklistController {
    private ChecklistView view;

    public ChecklistController(ChecklistView view) {
        this.view = view;
        initController();
    }

    private void initController() {
        view.addTaskButton.addActionListener(e -> addTask());
        view.addSubtaskButton.addActionListener(e -> addSubtask());
        view.toggleButton.addActionListener(e -> toggleTask());
    }

    private void addTask() {
        String title = JOptionPane.showInputDialog("Task name:");
        if (title == null || title.isEmpty()) return;

        Task task = new Task(title);
        DefaultMutableTreeNode node = new DefaultMutableTreeNode(task);
        view.rootNode.add(node);
        view.treeModel.reload();
    }

    private void addSubtask() {
        DefaultMutableTreeNode selected =
                (DefaultMutableTreeNode) view.tree.getLastSelectedPathComponent();

        if (selected == null || !(selected.getUserObject() instanceof Task)) {
            JOptionPane.showMessageDialog(view, "Select a task first.");
            return;
        }

        String title = JOptionPane.showInputDialog("Subtask name:");
        if (title == null || title.isEmpty()) return;

        Task subtask = new Task(title);
        Task parentTask = (Task) selected.getUserObject();
        parentTask.addSubtask(subtask);

        selected.add(new DefaultMutableTreeNode(subtask));
        view.treeModel.reload(selected);
    }

    private void toggleTask() {
        DefaultMutableTreeNode selected =
                (DefaultMutableTreeNode) view.tree.getLastSelectedPathComponent();

        if (selected == null || !(selected.getUserObject() instanceof Task)) return;

        Task task = (Task) selected.getUserObject();
        task.toggleCompleted();
        view.treeModel.nodeChanged(selected);
    }
}
