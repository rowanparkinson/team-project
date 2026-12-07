package use_case.undo_redo;

import entity.Layer;
import java.util.Objects;

/**
 * Command for toggling a layer's visibility, supporting undo and redo.
 */
public class ToggleVisibilityCommand implements EditCommand {
    private final Layer layer;

    public ToggleVisibilityCommand(Layer layer) {
        this.layer = Objects.requireNonNull(layer);
    }

    @Override
    public void execute() {
        layer.toggleLayer();
    }

    @Override
    public void undo() {
        layer.toggleLayer();
    }
}