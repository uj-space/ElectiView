package electiview.patterns.adapter;

import electiview.models.Review;
import electiview.models.User;

/**
 * Adapter for displaying reviews in Admin logs format.
 * Formats reviews as plain text for monitoring and auditing purposes.
 */
public class AdminReviewAdapter extends ReviewDisplayAdapterBase {
    
    /**
     * Displays review in plain text format for admin logs
     */
    @Override
    public String displayReview(Review review, User reviewer) {
        if (review == null || reviewer == null) {
            return "[Invalid Review]";
        }
        
        return String.format(
            "Review by %s (%s)\n" +
            "Rating: %s\n" +
            "Status: %s\n" +
            "Date: %s\n" +
            "Comments: %s",
            reviewer.getName(),
            reviewer.getUserType(),
            buildRatingDisplayPlain(review.getRating()),
            review.getStatus(),
            DATE_FORMAT.format(review.getCreatedAt()),
            review.getComments() != null ? review.getComments() : "No comments"
        );
    }
}
