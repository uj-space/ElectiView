package electiview.patterns.observer;

import electiview.models.Review;

public class RejectedReviewObserver extends AdminNotificationObserver {
    
    @Override
    public void onReview(Review review) {
        System.out.println("[ADMIN NOTIFICATION] Review rejected - Review ID: " + review.getReviewId());
    }
}
