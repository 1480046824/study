package com.yq.bridge;

/**
 * 扩展抽象化角色
 */
public class Windows extends OperatingSystem {
    public Windows(VideoFile videoFile) {
        super(videoFile);
    }

    @Override
    public void play(String fileName) {
        getVideoFile().decode(fileName);
    }
}
