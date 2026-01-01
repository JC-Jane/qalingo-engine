/**
 * Local minimal stub replacing the dead org.hoteia.tools:rich-snippets-mapping:0.2 artifact
 * (Hoteia's own library; its Maven repo no longer exists). Only the accessors used by
 * qalingo's web view-bean layer are kept. Rich-snippet SEO output is not exercised by the
 * persistence tests this build targets.
 */
package org.hoteia.tools.richsnippets.mapping.datavocabulary.pojo;

public class ReviewDataVocabularyPojo {

    private String itemreviewed;
    private String reviewer;
    private String dtreviewed;
    private String summary;
    private String description;
    private String rating;

    public String getItemreviewed() {
        return itemreviewed;
    }

    public void setItemreviewed(String itemreviewed) {
        this.itemreviewed = itemreviewed;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getDtreviewed() {
        return dtreviewed;
    }

    public void setDtreviewed(String dtreviewed) {
        this.dtreviewed = dtreviewed;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

}
