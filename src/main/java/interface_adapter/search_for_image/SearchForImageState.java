package interface_adapter.search_for_image;

import java.util.List;
import use_case.search_for_image.SearchImageResult;

/**
 * The state for the Search for Image view model.
 */
public class SearchForImageState {
    private List<SearchImageResult> results;
    private SearchImageResult selectedResult;
    private String errorMessage;

    public void setResults(List<SearchImageResult> results) {
        this.results = results;
    }

    public List<SearchImageResult> getResults() {
        return this.results;
    }

    public void setSelectedResult(SearchImageResult selectedResult) {
        this.selectedResult = selectedResult;
    }

    public SearchImageResult getSelectedResult() {
        return this.selectedResult;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }
}
