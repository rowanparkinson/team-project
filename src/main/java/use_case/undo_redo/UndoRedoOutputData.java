package use_case.undo_redo;

/**
 * Output data for the undo/redo use case. Contains whether undo and redo are available commands.
 */
public class UndoRedoOutputData {
    private final boolean canUndo;
    private final boolean canRedo;

    public UndoRedoOutputData(boolean canUndo, boolean canRedo) {
        this.canUndo = canUndo;
        this.canRedo = canRedo;
    }

    public boolean canUndo() {
        return canUndo;
    }

    public boolean canRedo() {
        return canRedo;
    }
}