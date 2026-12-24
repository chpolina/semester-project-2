package common;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class Player {

    private final int id;
    private final String name;
    private int position = 1;
    private boolean ready = false;
    private final ArrayList<CardType> cards = new ArrayList<>();
    private boolean shield = false;
    private boolean slowed = false;
    private boolean frozen = false;
    private boolean cardUsed = false;

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " (номер:" + id + ")";
    }
}
