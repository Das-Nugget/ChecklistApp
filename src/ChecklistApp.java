import javax.swing.*;

public class ChecklistApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChecklistView view = new ChecklistView();
            new ChecklistController(view);
            view.setVisible(true);
        });
    }
}