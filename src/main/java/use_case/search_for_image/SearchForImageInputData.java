package use_case.search_for_image;

/**
 * Input data for the search for image use case. Includes the search query.
 */
public class SearchForImageInputData {

    private final String query;

    public SearchForImageInputData(String query) {
        this.query = query;
    }

    public String getQuery() {
        return this.query;
    }
}
