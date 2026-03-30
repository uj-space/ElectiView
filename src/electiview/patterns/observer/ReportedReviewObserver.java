package electiview.patterns.observer;

import electiview.models.Review;

public class ReportedReviewObserver extends AdminNotificationObserver {
    
    @Override
    public void onReview(Review review) {
        System.out.println("[ADMIN ALERT] Review reported - Review ID: " + review.getReviewId() + 
                          ", Report Count: " + review.getReportCount());
    }
}
