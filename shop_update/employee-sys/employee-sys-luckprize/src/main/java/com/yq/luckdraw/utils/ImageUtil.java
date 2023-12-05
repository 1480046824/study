package com.yq.luckdraw.utils;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * @Classname ImageUtil
 * @Description 图片工具类
 * @Date 2023/11/1 13:39
 * @Created by Administrator
 */
public class ImageUtil {

    /**

     * @throws IOException
     */
    /**
     * 修改图片转换为jpg格式
     * @param inputFile 原始图片所在文件对象
     * @param formatName 图片要转化成格式
     * @param height 图片高
     * @param width 图片宽
     * @throws IOException
     */
    public static void change2jpg(File inputFile,String formatName,int height,int width) throws IOException {
        // read a jpeg from a inputFile
        BufferedImage bufferedImage = ImageIO.read(inputFile);

        //修改图片大小
        ImageUtil.resizeByAspectImage(bufferedImage, height, width);

        //完成图片的保存
        ImageIO.write(bufferedImage, formatName, inputFile);
    }

    /**
     * 按比例缩放
     * @param img  原始图片数据缓存流对象
     * @param height 图片高
     * @param width 图片宽
     * @return 返回修改图片数据缓存流对象
     */
    public static BufferedImage resizeByAspectImage(BufferedImage img, int height, int width){
        int ori_width = img.getWidth();
        int ori_height = img.getHeight();
        float ratio_w = (float)width/ori_width;
        float ratio_h = (float)height/ori_height;
        int new_width = (ratio_w < ratio_h) ? width : (int)(ratio_h * ori_width);
        int new_height = (ratio_h < ratio_w) ? height : (int)(ratio_w * ori_height);
        System.out.println(new_height);
        System.out.println(new_width);
        Image tmp = img.getScaledInstance(new_width, new_height, Image.SCALE_SMOOTH);
        BufferedImage resized = new BufferedImage(new_width, new_height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = resized.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();
        return resized;
    }


    /**
     * 不按比例缩放
     * @param img  原始图片数据缓存流对象
     * @param height 图片高
     * @param width 图片宽
     * @return 返回修改图片数据缓存流对象
     */
    public static BufferedImage resizeImage(BufferedImage img, int height, int width){
        Image tmp = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = resized.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();
        return resized;
    }
}
