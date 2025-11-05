import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TileBag implements Serializable {
    List<Tile> Tiles;

    public TileBag() {
        Tiles = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('?'));
        }
        for (int i = 0; i < 9; i++) {
            Tiles.add(new Tile('A'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('B'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('C'));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('D'));
        }
        for (int i = 0; i < 12; i++) {
            Tiles.add(new Tile('E'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('F'));
        }
        for (int i = 0; i < 3; i++) {
            Tiles.add(new Tile('G'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('H'));
        }
        for (int i = 0; i < 9; i++) {
            Tiles.add(new Tile('I'));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('J'));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('K'));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('L'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('M'));
        }
        for (int i = 0; i < 6; i++) {
            Tiles.add(new Tile('N'));
        }
        for (int i = 0; i < 8; i++) {
            Tiles.add(new Tile('O'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('P'));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('Q'));
        }
        for (int i = 0; i < 6; i++) {
            Tiles.add(new Tile('R'));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('S'));
        }
        for (int i = 0; i < 6; i++) {
            Tiles.add(new Tile('T'));
        }
        for (int i = 0; i < 4; i++) {
            Tiles.add(new Tile('U'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('V'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('W'));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('X'));
        }
        for (int i = 0; i < 2; i++) {
            Tiles.add(new Tile('Y'));
        }
        for (int i = 0; i < 1; i++) {
            Tiles.add(new Tile('Z'));
        }

        Collections.shuffle(Tiles);
    }
    public TileBag(TileBag original) {
        this.Tiles = new ArrayList<>();
        for (Tile tile : original.Tiles) {
            this.Tiles.add(new Tile(tile)); // Deep copy of each tile
        }
    }

    public Tile DrawTile(){
        Tile Drawntile;
        if(!Tiles.isEmpty()){
            Drawntile = Tiles.get(0);
            Tiles.remove(0);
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
