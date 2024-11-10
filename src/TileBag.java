import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TileBag {
    List<Tile> Tiles;

    public TileBag() {
        Tiles = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile(' ', 0));
        }
        for (int i = 0; i < 9; i++) {
            Tiles.add(new Tile('A', 1));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('B', 3));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('C', 3));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('D', 2));
        }
        for (int i = 0; i < 12; i++) {
            Tiles.add(new Tile('E', 1));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('F', 4));
        }
        for (int i = 0; i < 3; i++) {
            Tiles.add(new Tile('G', 2));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('H', 4));
        }
        for (int i = 0; i < 9; i++) {
            Tiles.add(new Tile('I', 1));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('J', 8));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('K', 5));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('L', 1));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('M', 3));
        }
        for (int i = 0; i < 6; i++) {
            Tiles.add(new Tile('N', 1));
        }
        for (int i = 0; i < 8; i++) {
            Tiles.add(new Tile('O', 1));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('P', 3));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('Q', 10));
        }
        for (int i = 0; i < 6; i++) {
            Tiles.add(new Tile('R', 1));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('S', 1));
        }
        for (int i = 0; i < 6; i++) {
            Tiles.add(new Tile('T', 1));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('U', 1));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('V', 4));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('W', 4));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('X', 8));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('Y', 4));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('V', 10));
        }

        Collections.shuffle(Tiles);
    }

    public Tile DrawTile(){
        Tile Drawntile;
        if(!Tiles.isEmpty()){
            Drawntile = Tiles.getFirst();
            Tiles.removeFirst();
            return Drawntile;
        }
        return null;
    }

    public static void main(String[] args) {
        TileBag bag = new TileBag();

        System.out.println(bag.Tiles.size());
        System.out.println(bag.DrawTile().getLetter());
        System.out.println(bag.Tiles.size());
        System.out.println(bag.DrawTile().getLetter());
    }
}
