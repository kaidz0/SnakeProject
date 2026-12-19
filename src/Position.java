import java.util.Objects;

public final class Position {
    final private int x;
    final private int y;


    public Position(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Position)){
            return false;
        }
        Position pos = (Position) obj;
        return this.x == pos.x && this.y == pos.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return String.format("(%d, %d)", x, y);
    }

    public Position goToDirection(Direction direction){
        if (direction == null) {
            throw new IllegalArgumentException("Направление не может быть null");
        }

        return new Position(x + direction.getDx(), y + direction.getDy());
    }
}
