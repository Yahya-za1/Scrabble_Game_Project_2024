import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ScrabbleControl implements ActionListener {
    ScrabbleFrame frame;
    public ScrabbleControl(ScrabbleFrame Frame){
        this.frame = Frame;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String[] position = e.getActionCommand().split(" ");
        frame.play(Integer.parseInt(position[0]), Integer.parseInt(position[1]));
    }
}