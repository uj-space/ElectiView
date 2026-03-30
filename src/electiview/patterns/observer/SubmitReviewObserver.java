package electiview.patterns.observer;

import electiview.models.Review;

public class SubmitReviewObserver extends AdminNotificationObserver {
    
    @Override
    public void onReview(Review review) {
        System.out.println("[ADMIN NOTIFICATION] New review submitted - Review ID: " + review.getReviewId());
    }
}
