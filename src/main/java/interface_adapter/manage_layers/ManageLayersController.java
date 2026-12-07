package interface_adapter.manage_layers;

import use_case.manage_layers.LayerInputData;
import use_case.manage_layers.ManageLayersInputBoundary;
import use_case.manage_layers.ReorderLayersInputData;

/**
 * Controller for managing layers in a Project. Includes reodering,
 * toggling visibility, and deleting.
 */
public class ManageLayersController {
    private final ManageLayersInputBoundary interactor;

    public ManageLayersController(ManageLayersInputBoundary interactor) {
        this.interactor = interactor;
    }

    /** Changes a layers position in the List of layer,s. */
    public void reorderLayer(String projectId, int fromIndex, int toIndex) {
        interactor.reorderLayer(new ReorderLayersInputData(projectId, fromIndex, toIndex));
    }

    /** Toggles the visibility of the layer at the given index. */
    public void toggleVisibility(String projectId, int layerIndex) {
        interactor.toggleVisibility(new LayerInputData(projectId, layerIndex));
    }

    /** Deletes a layer at the given index.*/
    public void deleteLayer(String projectId, int layerIndex) {
        interactor.deleteLayer(new LayerInputData(projectId, layerIndex));
    }
}