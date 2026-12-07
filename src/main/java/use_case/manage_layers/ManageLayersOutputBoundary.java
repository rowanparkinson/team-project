package use_case.manage_layers;

/**
 * Output boundary for the manage layers use case.
 */
public interface ManageLayersOutputBoundary {
    void prepareSuccessView(ManageLayersOutputData outputData);
    void prepareFailView(String errorMessage);
}

