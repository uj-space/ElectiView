package electiview.patterns.observer;

import electiview.models.Review;

public interface ReviewObserver {
    void onReview(Review review);
}
