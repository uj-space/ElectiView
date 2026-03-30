package electiview.patterns.adapter;

import electiview.models.Review;
import electiview.models.User;

/**
 * Adapter Interface for converting Review objects to display-friendly format.
 * Adapts the internal Review domain model to UI presentation requirements.
 */
public interface ReviewDisplayAdapter {
    /**
     * Displays a Review in the appropriate format for this adapter
     */
    String displayReview(Review review, User reviewer);
}
