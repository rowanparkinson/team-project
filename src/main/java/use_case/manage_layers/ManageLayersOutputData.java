package use_case.manage_layers;

import entity.Canvas;

/**
 * Output data for the manage layers use case, included the updated canvas
 * and modified layer.
 */
public class ManageLayersOutputData {
    private final Canvas updatedCanvas;
    private final String selectedLayerName;   // null after a delete

    public ManageLayersOutputData(Canvas updatedCanvas, String selectedLayerName) {
        this.updatedCanvas = updatedCanvas;
        this.selectedLayerName = selectedLayerName;
    }

    public Canvas getUpdatedCanvas() {
        return updatedCanvas;
    }

    public String getSelectedLayerName() {
        return selectedLayerName;
    }
}
