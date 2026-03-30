package electiview.patterns.observer;

import electiview.models.Review;

public class ApprovedReviewObserver extends AdminNotificationObserver {
    
    @Override
    public void onReview(Review review) {
        System.out.println("[ADMIN NOTIFICATION] Review approved - Review ID: " + review.getReviewId());
    }
}
