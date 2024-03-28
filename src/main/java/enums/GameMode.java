package enums;

public enum GameMode {
    A_TYPE("A Type"),
    B_TYPE("B Type");

    private final String string;

    GameMode(String string) {
        this.string = string;
    }

    public String getString() {
        return string;
    }
}
