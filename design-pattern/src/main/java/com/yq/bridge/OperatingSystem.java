package com.yq.bridge;

/**
 * 抽象化角色
 */
public abstract class OperatingSystem {
    private VideoFile videoFile;

    public VideoFile getVideoFile() {
        return videoFile;
    }

    public void setVideoFile(VideoFile videoFile) {
        this.videoFile = videoFile;
    }

    public OperatingSystem(VideoFile videoFile) {
        this.videoFile = videoFile;
    }

    public abstract void play(String fileName);
}
