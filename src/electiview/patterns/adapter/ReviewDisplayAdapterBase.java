package electiview.patterns.adapter;

import electiview.models.Review;
import electiview.models.User;
import java.text.SimpleDateFormat;

/**
 * Abstract Base Class for Review Display Adapters.
 * Contains shared helper methods used by all concrete adapter implementations.
 */
public abstract class ReviewDisplayAdapterBase implements ReviewDisplayAdapter {
    
    protected static final String RATING_STAR = "★";
    protected static final String EMPTY_STAR = "☆";
    protected static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MMM dd, yyyy HH:mm");
    
    /**
     * Abstract method to be implemented by subclasses
     */
    @Override
    public abstract String displayReview(Review review, User reviewer);
    
    /**
     * Helper method: Build visual rating display with stars (HTML version for GUI)
     * Uses HTML entities for proper rendering in JEditorPane
     */
    protected String buildRatingDisplay(int rating) {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i < rating) {
                stars.append("<span style='color: #000000; font-size: 1.2em;'>&#9733;</span>");
            } else {
                stars.append("<span style='color: #D3D3D3; font-size: 1.2em;'>&#9734;</span>");
            }
        }
        return stars.append(" <span style='color: #000000;'>(").append(rating).append("/5)</span>").toString();        
    }
    
    /**
     * Helper method: Build plain text rating display with stars (no HTML tags)
     * Used for summary and monitor displays that don't support HTML rendering
     */
    protected String buildRatingDisplayPlain(int rating) {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i < rating) {
                stars.append(RATING_STAR);
            } else {
                stars.append(EMPTY_STAR);
            }
        }
        return stars.append(" (").append(rating).append("/5)").toString();
    }
    
    /**
     * Helper method: Determine status color for HTML display
     */
    protected String getStatusColor(String status) {
        if ("APPROVED".equals(status)) {
            return "#008000"; // Green
        } else if ("REJECTED".equals(status)) {
            return "#FF0000"; // Red
        } else {
            return "#FFA500"; // Orange (PENDING)
        }
    }
    
    /**
     * Helper method: Build report count badge for display
     */
    protected String buildReportBadge(int reportCount) {
        if (reportCount > 0) {
            String badgeColor = reportCount >= 5 ? "#FF0000" : "#FFA500";
            return String.format(" <span style='background-color: %s; color: white; padding: 2px 5px; border-radius: 3px; font-size: 0.75em;'>%d reports</span>", 
                badgeColor, reportCount);
        }
        return "";
    }
    
    /**
     * Helper method: Escape HTML special characters
     */
    protected String escapeHtml(String text) {
        if (text == null) return "";
        return text
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
}
