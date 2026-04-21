package moviesearch.dto;

import moviesearch.utils.Constants;

public class VideoResponse {
    private String id;
    private String key;
    private String name;
    private String site;
    private String type;
    private int size;

    public VideoResponse() {
    }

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

    public boolean isYouTube() {
        return "YouTube".equalsIgnoreCase(site) || "Youtube".equalsIgnoreCase(site);
    }

    public boolean isTrailer() {
        return "Trailer".equalsIgnoreCase(type);
    }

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