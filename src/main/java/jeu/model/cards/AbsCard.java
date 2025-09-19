package jeu.model.cards;


import jeu.enums.CardBack;
import jeu.enums.CardType;
import jeu.model.Game;

public abstract class AbsCard {

    protected int id;
    protected String name;
    protected CardType type;
    protected CardBack back;

    public CardBack getBack() {
        return back;
    }

    public abstract void resolve(Game game);
}
