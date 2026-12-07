package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandManager {
    private final Deque<CartCommand> history = new ArrayDeque<>();
    public void execute(CartCommand c) {
        c.execute();
        history.push(c);
    }

    public boolean undo() {
        if (history.isEmpty()) {
            return false;
        }
        history.peek().undo();
        history.pop();
        return true;
    }

    public void clear() {
        history.clear();
    }
}
