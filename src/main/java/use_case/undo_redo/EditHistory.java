package use_case.undo_redo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;

/**
 * Manages the history of project edits using undo and redo stacks.
 * Executes edit commands and notifies listeners when the history changes.
 */
public class EditHistory {
    private final Deque<EditCommand> undoStack = new ArrayDeque<>();
    private final Deque<EditCommand> redoStack = new ArrayDeque<>();
    private final List<Runnable> listeners = new ArrayList<>();

    /**
     * Registers a listener to be notified when the edit history changes.
     */
    public void addListener(Runnable listener) {
        listeners.add(Objects.requireNonNull(listener));
    }

    /**
     * Notifies all registered listeners that the edit history has changed.
     */
    private void notifyListeners() {
        for (Runnable listener : new ArrayList<>(listeners)) {
            listener.run();
        }
    }

    /**
     * Executes an edit command, adds it to the undo history, and clears the redo history.
     */
    public void execute(EditCommand command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();
        notifyListeners();
    }

    /**
     * Reverses the most recent edit command.
     */
    public boolean undo() {
        if (!canUndo()) {
            return false;
        }

        EditCommand command = undoStack.peek();
        command.undo();
        undoStack.pop();
        redoStack.push(command);
        notifyListeners();
        return true;
    }

    /**
     * Reapplies the most recently undone edit command.
     */
    public boolean redo() {
        if (!canRedo()) {
            return false;
        }

        EditCommand command = redoStack.peek();
        command.execute();
        redoStack.pop();
        undoStack.push(command);
        notifyListeners();
        return true;
    }

    /**
     * Checks whether there are commands available to undo.
     */
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    /**
     * Checks whether there are commands available to redo.
     */
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    /**
     * Clears both the undo and redo histories.
     */
    public void clear() {
        undoStack.clear();
        redoStack.clear();
        notifyListeners();
    }
}