package use_case.manage_layers;

/**
 * Input boundary for the manage layers use case.
 */
public interface ManageLayersInputBoundary {
    void reorderLayer(ReorderLayersInputData inputData);

    void toggleVisibility(LayerInputData inputData);

    void deleteLayer(LayerInputData inputData);
}
