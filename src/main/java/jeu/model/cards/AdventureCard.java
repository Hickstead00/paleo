package jeu.model.cards;

import jeu.enums.CardBack;
import jeu.enums.CardType;
import jeu.model.Game;

import java.util.List;
import java.util.Map;

public class AdventureCard extends AbsCard{

    private List<Option> options;

    public AdventureCard() {}

    public List<Option> getOptions() {
        return options;
    }

    @Override
    public void resolve(Game game) {
        // a faire plus tard
    }

    public static class Option {
        private String description;
        private Map<String, Object> requirements;
        private Map<String, Object> effects;

        public String getDescription() {
            return description;
        }

        public Map<String, Object> getRequirements() {
            return requirements;
        }

        public Map<String, Object> getEffects() {
            return effects;
        }
    }
}
