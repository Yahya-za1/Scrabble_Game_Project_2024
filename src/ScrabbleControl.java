import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ScrabbleControl implements ActionListener {
    private ScrabbleFrame frame;

    public ScrabbleControl(ScrabbleFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String[] position = e.getActionCommand().split(" ");
        int row = Integer.parseInt(position[0]);
        int col = Integer.parseInt(position[1]);
        frame.play(row, col); // Call the play method in ScrabbleFrame
    }
}

