package com.yq.bridge;

/**
 * 具体实现化角色
 */
public class AVIFile implements VideoFile{
    @Override
    public void decode(String fileName) {
        System.out.println("AVI decode: " + fileName);
    }
}
