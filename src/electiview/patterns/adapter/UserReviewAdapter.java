package electiview.patterns.adapter;

import electiview.models.Review;
import electiview.models.User;

/**
 * Adapter for displaying reviews in User Summary format.
 * Formats reviews as concise summaries for table displays.
 */
public class UserReviewAdapter extends ReviewDisplayAdapterBase {
    
    /**
     * Displays review as a summary for user's reviews table
     */
    @Override
    public String displayReview(Review review, User reviewer) {
        if (review == null || reviewer == null) {
            return "[Invalid Review]";
        }
        
        String commentsPreview = review.getComments() != null && !review.getComments().isEmpty()
            ? review.getComments().substring(0, Math.min(50, review.getComments().length())) + "..."
            : "No comments";
        
        return String.format(
            "%s (%s) - %s - %s",
            reviewer.getName(),
            reviewer.getUserType(),
            buildRatingDisplayPlain(review.getRating()),
            commentsPreview
        );
    }
}
