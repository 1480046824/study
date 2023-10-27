package com.yq.bridge;

/**
 * 具体实现化角色
 */
public class RMVBFile implements VideoFile {
    @Override
    public void decode(String fileName) {
        System.out.println("rmvb decode: "+fileName );
    }
}
