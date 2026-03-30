package electiview.patterns.observer;

import electiview.models.Review;

public class ReviewNotifier {
    private static ReviewNotifier instance;
    private ReviewObserver submitObserver;
    private ReviewObserver reportedObserver;
    private ReviewObserver approvedObserver;
    private ReviewObserver rejectedObserver;
    
    private ReviewNotifier() {
        this.submitObserver = new SubmitReviewObserver();
        this.reportedObserver = new ReportedReviewObserver();
        this.approvedObserver = new ApprovedReviewObserver();
        this.rejectedObserver = new RejectedReviewObserver();
    }
    
    public static synchronized ReviewNotifier getInstance() {
        if (instance == null) {
            instance = new ReviewNotifier();
        }
        return instance;
    }
    
    public void notifyReviewSubmitted(Review review) {
        submitObserver.onReview(review);
    }
    
    public void notifyReviewReported(Review review) {
        reportedObserver.onReview(review);
    }
    
    public void notifyReviewApproved(Review review) {
        approvedObserver.onReview(review);
    }
    
    public void notifyReviewRejected(Review review) {
        rejectedObserver.onReview(review);
    }
}
