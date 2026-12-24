package common;

public enum CardType {

    STEAL("Кража"),
    SHIELD("Щит"),
    SLOW_DOWN("Замедление"),
    FREEZE("Заморозка");

    private final String title;

    CardType(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
