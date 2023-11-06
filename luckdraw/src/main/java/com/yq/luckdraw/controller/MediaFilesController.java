package com.yq.luckdraw.controller;

import com.yq.luckdraw.mapper.UserMapper;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.utils.ImageUtil;
import com.yq.luckdraw.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotNull;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.UUID;

@RestController
@RequestMapping("/media")
@Validated
public class MediaFilesController {

    //图片存储路径
    @Value("${common.path}")
    private String path;
    @Autowired
    @Lazy
    private MediaFilesController mediaFilesController;
    @Autowired
    private UserMapper userMapper;

    /**
     * 上传图片
     *
     * @param image 图片（文件）
     * @return 统一结果返回类(返回图片相对路径)
     */
    @Transactional
    @PostMapping("/upload")
    public Result upload(@NotNull(message = "图片不能为空") @RequestPart("image") MultipartFile image,
                         HttpServletRequest request) throws IOException {
/*      //mio的处理流程
        //创建临时文件
        File tempFile = File.createTempFile("minio", ".temp");
        fileData.transferTo(tempFile);
        String localFilePath = tempFile.getAbsolutePath();

        //准备上传文件的信息
        UploadFileParamsDto uploadFileParamsDto = new UploadFileParamsDto();
        uploadFileParamsDto.setFilename(fileData.getOriginalFilename());
        uploadFileParamsDto.setFileSize(fileData.getSize());
        uploadFileParamsDto.setFileType(fileData.getContentType());
        return mediaFilesService.uploadFile(companyId,uploadFileParamsDto,localFilePath,objectName);
*/
        User user = new User();
        user.setUserImage(UUID.randomUUID() + ".jpg");
        if (image != null) {
            mediaFilesController.saveOrUpdateImageFile(user, image, request);
        }
        return Result.success(user.getUserImage());
    }

    /**
     * 下载文件
     *
     * @param response 响应对象
     * @return 返回图片字节流
     */
    @GetMapping("/download")
    public void download(@NotNull(message = "图片路径不能为空")@RequestParam String fileName, HttpServletResponse response) {
        if (fileName != null && !fileName.equals("")) {
            //设置文件路径
            File file = new File("E:\\idea\\idea_project\\study\\luckdraw" + path + fileName);
            if (file.exists()) {
                // 设置强制下载不打开
                response.setContentType("application/force-download");
                // 设置文件名
                response.addHeader("Content-Disposition", "attachment;fileName=" + fileName);
                byte[] buff = new byte[1024];
                BufferedInputStream bis = null;
                OutputStream os = null;
                try {
                    os = response.getOutputStream();
                    bis = new BufferedInputStream(new FileInputStream(file));
                    int i = bis.read(buff);
                    while (i != -1) {
                        os.write(buff, 0, buff.length);
                        os.flush();
                        i = bis.read(buff);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    if (bis != null) {
                        try {
                            bis.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
       /* return Result.fail("下载失败");*/
    }
        /**
         * 保存上传的图片
         *
         * @param bean
         * @param image   图片
         * @param request request请求对象
         * @throws IOException io异常
         */
        public void saveOrUpdateImageFile (User bean, MultipartFile image, HttpServletRequest request)
            throws IOException {
            //设置图片存储路径
            File file = new File("E:\\idea\\idea_project\\study\\luckdraw" +path + bean.getUserImage());
            System.out.println("RealPath:" + "E:\\idea\\idea_project\\study\\luckdraw" +path + bean.getUserImage());

            //如果父目录不存在则创建一个父目录
            if (!file.getParentFile().exists())
                file.getParentFile().mkdirs();
            System.out.println("父级目录："+file.getParentFile());
            System.out.println("first: " + file.length());
            //将图片赋予该新创建的文件中
            image.transferTo(file);
            System.out.println("change: " + file.length());
            BufferedImage img = ImageUtil.change2jpg(file); //修改图片转换为jpg格式
            BufferedImage resize = ImageUtil.resizeImage(img, 56, 56);//修改图片大小(第一个参数是源文件， 最后一个是目标文件。)
            ImageIO.write(resize, "jpg", file); //完成图片的保存
        }

    }
