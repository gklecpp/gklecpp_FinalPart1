package command;

/**
 * Command: encapsulates a reversible shopping cart operation.
 */
public interface CartCommand {
    void execute();
    void undo();
}
