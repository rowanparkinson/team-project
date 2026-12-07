package interface_adapter.search_for_image;

import use_case.search_for_image.SearchForImageInputBoundary;
import use_case.search_for_image.SearchForImageInputData;

/**
 * Controller for searching for images using a search query.
 */
public class SearchForImageController {

    private final SearchForImageInputBoundary searchForImageInteractor;

    public SearchForImageController(SearchForImageInputBoundary searchForImageInteractor) {
        this.searchForImageInteractor = searchForImageInteractor;
    }

    public void execute(String query) {
        SearchForImageInputData inputData = new SearchForImageInputData(query);
        searchForImageInteractor.execute(inputData);
    }
}
