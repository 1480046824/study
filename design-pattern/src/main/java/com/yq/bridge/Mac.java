package com.yq.bridge;

/**
 * 扩展抽象化角色
 */
public class Mac extends OperatingSystem {
    public Mac(VideoFile videoFile) {
        super(videoFile);
    }

    @Override
    public void play(String fileName) {
        getVideoFile().decode(fileName);
    }
}
