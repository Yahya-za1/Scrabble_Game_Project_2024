import java.io.*;

public class saveData implements Serializable {
    private TileBag bag;
    private Player[] players;
    private int currentPlayerIndex;
    private Board board;

    public saveData(TileBag bag, Player[] players, int currentPlayerIndex, Board board){
        this.bag = bag;
        this.players = players;
        this.currentPlayerIndex = currentPlayerIndex;
        this.board = board;
    }

    public File save(String dest) throws IOException {
        File file = new File(dest);
        FileWriter writer = new FileWriter(file);
        writer.close();
        FileOutputStream fout = new FileOutputStream(dest);
        ObjectOutputStream stream = new ObjectOutputStream(fout);
        stream.writeObject(this);
        stream.close();
        return file;
    }

    public static saveData load(String src) throws IOException, ClassNotFoundException {
        FileInputStream fin = new FileInputStream(src);
        ObjectInputStream stream = new ObjectInputStream(fin);
        return (saveData) stream.readObject();
    }

    public TileBag getBag(){
        return bag;
    }

    public Player[] getPlayers() {
        return players;
    }

    public int getCurrentPlayerIndex(){
        return currentPlayerIndex;
    }

    public Board getBoard() {
        return board;
    }
}
