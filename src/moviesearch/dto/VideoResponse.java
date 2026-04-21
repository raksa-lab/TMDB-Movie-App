package moviesearch.dto;

import moviesearch.utils.Constants;

/**
 * Data Transfer Object for video/trailer data from TMDB API.
 * Represents a single video (trailer, teaser, clip) from the API response.
 */
public class VideoResponse {
    private String id;
    private String key;          // YouTube video ID
    private String name;         // Video title
    private String site;         // Platform (YouTube, Vimeo)
    private String type;         // Type (Trailer, Teaser, Clip)
    private int size;            // Video quality (360, 480, 720, 1080)

    /**
     * Default constructor
     */
    public VideoResponse() {
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Check if this is a YouTube video
     * @return true if hosted on YouTube
     */
    public boolean isYouTube() {
        return "YouTube".equalsIgnoreCase(site) || "Youtube".equalsIgnoreCase(site);
    }

    /**
     * Check if this is a trailer
     * @return true if type is Trailer
     */
    public boolean isTrailer() {
        return "Trailer".equalsIgnoreCase(type);
    }

    /**
     * Get the full YouTube URL for this video
     * @return Full URL to watch the video
     */
    public String getYouTubeUrl() {
        if (isYouTube() && key != null && !key.isEmpty()) {
            return Constants.YOUTUBE_WATCH_URL + key;
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("VideoResponse{id='%s', key='%s', name='%s', site='%s', type='%s'}",
                id, key, name, site, type);
    }
}