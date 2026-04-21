package moviesearch.dto;

import java.util.List;

public class VideosList {
    private List<VideoResponse> results;

    public List<VideoResponse> getResults() {
        return results;
    }

    public void setResults(List<VideoResponse> results) {
        this.results = results;
    }

    public VideoResponse getFirstTrailer() {
        if (results == null) {
            return null;
        }
        for (VideoResponse video : results) {
            if (video.isTrailer() && video.isYouTube()) {
                return video;
            }
        }
        for (VideoResponse video : results) {
            if (video.isYouTube()) {
                return video;
            }
        }
        return null;
    }
}