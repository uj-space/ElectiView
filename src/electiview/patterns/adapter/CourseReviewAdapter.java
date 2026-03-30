package electiview.patterns.adapter;

import electiview.models.Review;
import electiview.models.User;

/**
 * Adapter for displaying reviews in Course Details format.
 * Formats reviews as HTML with rich styling for GUI rendering.
 */
public class CourseReviewAdapter extends ReviewDisplayAdapterBase {
    
    /**
     * Displays review in HTML format for course details
     */
    @Override
    public String displayReview(Review review, User reviewer) {
        if (review == null || reviewer == null) {
            return "[Invalid Review]";
        }
        
        String statusColor = getStatusColor(review.getStatus());
        String reportBadge = buildReportBadge(review.getReportCount());
        
        return String.format(
            "<div style='border: 1px solid #ccc; padding: 10px; margin: 8px 0; border-radius: 5px; background-color: #f9f9f9;'>" +
            "<b>Review ID: %d</b> | <b>By: %s</b> <span style='color: gray; font-size: 0.85em;'>(%s)</span>" +
            "%s" +
            "<br><span style='color: #FFD700;'>%s</span> " +
            "<span style='color: %s; font-size: 0.85em; font-weight: bold;'>[%s]</span>" +
            "<br><span style='color: gray; font-size: 0.8em;'>%s</span>" +
            "<br><span style='color: #0066CC; cursor: pointer;'><u><a href='%d'>Get Email</a></u></span>" +
            "<br><p style='margin: 5px 0;'><b>Comments:</b> %s</p>" +
            "</div>",
            review.getReviewId(),
            reviewer.getName(),
            reviewer.getUserType(),
            reportBadge,
            buildRatingDisplay(review.getRating()),
            statusColor,
            review.getStatus(),
            DATE_FORMAT.format(review.getCreatedAt()),
            review.getReviewId(),
            review.getComments() != null ? escapeHtml(review.getComments()) : "<em>No comments</em>"
        );
    }
}
