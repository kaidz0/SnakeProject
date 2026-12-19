import java.util.*;

public class Snake {
    private final Deque<Position> deque;
    private final HashSet<Position> hashSet;

    private Direction currentDirection = Direction.RIGHT;

    public Snake(Position start) {
        if (start == null) {
            throw new IllegalArgumentException("Позиция не может быть null");
        }
        deque = new ArrayDeque<>();
        hashSet = new HashSet<>();
        Collections.addAll(deque, start.goToDirection(Direction.LEFT).goToDirection(Direction.LEFT), start.goToDirection(Direction.LEFT), start);
        Collections.addAll(hashSet, start.goToDirection(Direction.LEFT).goToDirection(Direction.LEFT), start.goToDirection(Direction.LEFT), start);
    }

    private void movePrivate(Direction direction, boolean eatFlag) {
        if (direction == null) {
            throw new IllegalArgumentException("Направление не может быть null");
        }

        if (currentDirection.isOpposite(direction)) {
            direction = currentDirection;
        }

        Position newHead = deque.getLast().goToDirection(direction);

        if (!eatFlag) {
            hashSet.remove(deque.getFirst());
            deque.removeFirst();
        }

        deque.addLast(newHead);
        hashSet.add(newHead);
        currentDirection = direction;
    }

    public void move(Direction direction) {
        movePrivate(direction, false);
    }

    public void move(Direction direction, boolean eatFlag) {
        movePrivate(direction, eatFlag);
    }

    public Collection<Position> getAllPositionsInDeque() {
        return Collections.unmodifiableCollection(deque);
    }
    public Set<Position> getAllPositionsInHashSet() {
        return Collections.unmodifiableSet(hashSet);
    }

    public Direction getCurrentDirection() {
        return currentDirection;
    }

    public int getSizeOfSnake() {
        return deque.size();
    }

    public Position getHead() {
        return deque.getLast();
    }
    public Position getTail(){
        return deque.getFirst();
    }
    public boolean checkPosition(Position position) {
        return hashSet.contains(position);
    }
}