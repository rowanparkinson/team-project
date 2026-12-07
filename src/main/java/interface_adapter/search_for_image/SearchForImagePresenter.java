package interface_adapter.search_for_image;

import use_case.search_for_image.SearchForImageOutputBoundary;
import use_case.search_for_image.SearchForImageOutputData;

/**
 * Presenter for image search operations that updates the search view model
 * with search results or error messages.
 */
public class SearchForImagePresenter implements SearchForImageOutputBoundary {

    private final SearchForImageViewModel viewModel;

    public SearchForImagePresenter(SearchForImageViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(SearchForImageOutputData outputData) {
        final SearchForImageState state = viewModel.getState();
        state.setResults(outputData.getResults());
        state.setSelectedResult(null);
        state.setErrorMessage("");
        viewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        final SearchForImageState state = viewModel.getState();
        state.setErrorMessage(errorMessage);
        viewModel.notifyStateChanged();
    }
}
