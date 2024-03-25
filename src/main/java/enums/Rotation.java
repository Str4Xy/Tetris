package enums;

public enum Rotation {
    UP,
    RIGHT,
    DOWN,
    LEFT;

    public Rotation getNextRotation(Rotation current) {
        return switch (current) {
            case UP -> RIGHT;
            case RIGHT -> DOWN;
            case DOWN -> LEFT;
            case LEFT -> UP;
        };
    }
}
