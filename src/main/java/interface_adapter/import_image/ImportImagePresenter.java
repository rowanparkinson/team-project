package interface_adapter.import_image;

import interface_adapter.canvas.CanvasState;
import interface_adapter.canvas.CanvasViewModel;
import java.util.List;
import use_case.import_image.ImportImageOutputBoundary;
import use_case.import_image.ImportImageOutputData;

/**
 * Presenter for image import operations that updates the canvas view model.
 */
public class ImportImagePresenter implements ImportImageOutputBoundary {

    private final CanvasViewModel canvasViewModel;

    public ImportImagePresenter(CanvasViewModel canvasViewModel) {
        this.canvasViewModel = canvasViewModel;
    }

    @Override
    public void prepareSuccessView(ImportImageOutputData outputData) {
        final CanvasState canvasState = canvasViewModel.getState();
        final List<String> layerNames = outputData.getLayerNames();
        canvasState.addDrawnImage(outputData.getImageId(), outputData.getImage(), 0, 0, true);

        canvasState.setLayerNames(layerNames);
        canvasState.setErrorMessage("");
        canvasViewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        final CanvasState canvasState = canvasViewModel.getState();
        canvasState.setErrorMessage(errorMessage);
        canvasViewModel.notifyStateChanged();

    }
}
