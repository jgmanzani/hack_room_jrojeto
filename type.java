public enum type {

    FIRE,
    WATER,
    GRASS,
    NORMAL,
    FIGHTING,
    FLYING,
    POISON,
    GROUND,
    ROCK,
    BUG,
    GHOST,
    STEEL,
    ELECTRIC,
    PSYCHIC,
    ICE,
    DRAGON,
    DARK,
    FAIRY;

    public double effectivenessAgainst(type target) {
        return switch (this) {

            case NORMAL -> switch (target) {
                case ROCK, STEEL -> 0.5;
                case GHOST -> 0.0;
                default -> 1.0;
            };

            case FIRE -> switch (target) {
                case GRASS, BUG, ICE, STEEL -> 2.0;
                case FIRE, WATER, ROCK, DRAGON -> 0.5;
                default -> 1.0;
            };

            case WATER -> switch (target) {
                case FIRE, GROUND, ROCK -> 2.0;
                case WATER, GRASS, DRAGON -> 0.5;
                default -> 1.0;
            };

            case GRASS -> switch (target) {
                case WATER, GROUND, ROCK -> 2.0;
                case FIRE, GRASS, POISON, FLYING, BUG, DRAGON, STEEL -> 0.5;
                default -> 1.0;
            };

            case ELECTRIC -> switch (target) {
                case WATER, FLYING -> 2.0;
                case ELECTRIC, GRASS, DRAGON -> 0.5;
                case GROUND -> 0.0;
                default -> 1.0;
            };

            case ICE -> switch (target) {
                case GRASS, GROUND, FLYING, DRAGON -> 2.0;
                case FIRE, WATER, ICE, STEEL -> 0.5;
                default -> 1.0;
            };

            case FIGHTING -> switch (target) {
                case NORMAL, ICE, ROCK, DARK, STEEL -> 2.0;
                case POISON, FLYING, PSYCHIC, BUG, FAIRY -> 0.5;
                case GHOST -> 0.0;
                default -> 1.0;
            };

            case POISON -> switch (target) {
                case GRASS, FAIRY -> 2.0;
                case POISON, GROUND, ROCK, GHOST -> 0.5;
                case STEEL -> 0.0;
                default -> 1.0;
            };

            case GROUND -> switch (target) {
                case FIRE, ELECTRIC, POISON, ROCK, STEEL -> 2.0;
                case GRASS, BUG -> 0.5;
                case FLYING -> 0.0;
                default -> 1.0;
            };

            case FLYING -> switch (target) {
                case GRASS, FIGHTING, BUG -> 2.0;
                case ELECTRIC, ROCK, STEEL -> 0.5;
                default -> 1.0;
            };

            case PSYCHIC -> switch (target) {
                case FIGHTING, POISON -> 2.0;
                case PSYCHIC, STEEL -> 0.5;
                case DARK -> 0.0;
                default -> 1.0;
            };

            case BUG -> switch (target) {
                case GRASS, PSYCHIC, DARK -> 2.0;
                case FIRE, FIGHTING, POISON, FLYING, GHOST, STEEL, FAIRY -> 0.5;
                default -> 1.0;
            };

            case ROCK -> switch (target) {
                case FIRE, ICE, FLYING, BUG -> 2.0;
                case FIGHTING, GROUND, STEEL -> 0.5;
                default -> 1.0;
            };

            case GHOST -> switch (target) {
                case PSYCHIC, GHOST -> 2.0;
                case DARK -> 0.5;
                case NORMAL -> 0.0;
                default -> 1.0;
            };

            case DRAGON -> switch (target) {
                case DRAGON -> 2.0;
                case STEEL -> 0.5;
                case FAIRY -> 0.0;
                default -> 1.0;
            };

            case DARK -> switch (target) {
                case PSYCHIC, GHOST -> 2.0;
                case FIGHTING, DARK, FAIRY -> 0.5;
                default -> 1.0;
            };

            case STEEL -> switch (target) {
                case ICE, ROCK, FAIRY -> 2.0;
                case FIRE, WATER, ELECTRIC, STEEL -> 0.5;
                default -> 1.0;
            };

            case FAIRY -> switch (target) {
                case FIGHTING, DRAGON, DARK -> 2.0;
                case FIRE, POISON, STEEL -> 0.5;
                default -> 1.0;
            };
        };
    }
}