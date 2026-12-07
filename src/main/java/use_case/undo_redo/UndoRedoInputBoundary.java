package use_case.undo_redo;

/**
 * Input boundary for the undo/redo use case.
 */
public interface UndoRedoInputBoundary {

    void undo();

    void redo();
}