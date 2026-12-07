package use_case.undo_redo;

/**
 * Output boundary for the undo/redo use case.
 */
public interface UndoRedoOutputBoundary {

    void prepareSuccessView(UndoRedoOutputData outputData);

    void prepareFailView(String message, UndoRedoOutputData outputData);
}