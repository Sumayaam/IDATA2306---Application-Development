package edu.ntnu.group8.stayfinder;

public class Website {
    private int websiteId;
    private String websiteName;
    private String websiteUrl;

    // Constructor
    public Website(int websiteId, String websiteName, String websiteUrl) {
        this.websiteId = websiteId;
        this.websiteName = websiteName;
        this.websiteUrl = websiteUrl;
    }

    // Getters
    public int getWebsiteId() {
        return websiteId;
    }

    public String getWebsiteName() {
        return websiteName;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    // Setters
    public void setWebsiteId(int websiteId) {
        this.websiteId = websiteId;
    }

    public void setWebsiteName(String websiteName) {
        this.websiteName = websiteName;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    // toString method for easy printing
    @Override
    public String toString() {
        return "Website{" +
            "websiteId=" + websiteId +
            ", websiteName='" + websiteName + '\'' +
            ", websiteUrl='" + websiteUrl + '\'' +
            '}';
    }

}
