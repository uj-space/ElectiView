package electiview.patterns.observer;

import electiview.models.Review;

public abstract class AdminNotificationObserver implements ReviewObserver {
    
    @Override
    public abstract void onReview(Review review);
}
