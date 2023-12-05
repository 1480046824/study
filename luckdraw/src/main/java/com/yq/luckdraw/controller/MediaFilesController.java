package com.yq.luckdraw.controller;

import com.yq.luckdraw.mapper.PrizeMapper;
import com.yq.luckdraw.mapper.UserMapper;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.utils.ImageUtil;
import com.yq.luckdraw.utils.Result;
import com.yq.luckdraw.utils.exception.BusinessException;
import com.yq.luckdraw.utils.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotNull;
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
    @Autowired
    private PrizeMapper prizeMapper;

    /**
     * 上传图片
     *
     * @param image 图片（文件）
     * @return 统一结果返回类(返回图片相对路径)
     */
    @PostMapping("/upload")
    public Result upload(@NotNull(message = "图片不能为空") @RequestParam("image") MultipartFile image, @NotNull(message = "奖品id不能为空") Long prizeId,String prizeUrl) throws IOException {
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

        //删除旧照片
        if(prizeUrl != null){
            removeImageFile(prizeUrl);
        }

        User user = new User();
        String preName = image.getOriginalFilename().substring(image.getOriginalFilename().indexOf("."));
        user.setUserImage(UUID.randomUUID() + ".jpg");
        if (image != null) {
            try {
                mediaFilesController.saveOrUpdateImageFile(user, image);
            } catch (RuntimeException e) {
                e.printStackTrace();
                throw new SystemException("图片上传失败");
            }
        }

        //修改奖品图片路径
        PrizeDto prizeDto = new PrizeDto();
        prizeDto.setPrizeUrl(user.getUserImage());
        prizeDto.setPrizeId(prizeId);
        prizeMapper.updateByPrizeId(prizeDto);

        return Result.success(user.getUserImage());
    }

    /**
     * 下载文件
     *
     * @param response 响应对象
     * @return 返回图片字节流
     */
    @GetMapping("/download")
    public void download(@NotNull(message = "图片路径不能为空") @RequestParam String fileName, HttpServletResponse response) {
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
                    throw new SystemException("文件下载失败: response写入响应体异常");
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
     * @param image 图片
     * @throws IOException io异常
     */
    public void saveOrUpdateImageFile(User bean, MultipartFile image) {
        try {
            //设置图片存储路径
            File file = new File("E:\\idea\\idea_project\\study\\luckdraw" + path + bean.getUserImage());
            System.out.println("RealPath:" + "E:\\idea\\idea_project\\study\\luckdraw" + path + bean.getUserImage());

            //如果父目录不存在则创建一个父目录
            if (!file.getParentFile().exists())
                file.getParentFile().mkdirs();
            System.out.println("父级目录：" + file.getParentFile());
            System.out.println("first: " + file.length());
            //将图片赋予该新创建的文件中
            image.transferTo(file);
            System.out.println("change: " + file.length());
            ImageUtil.change2jpg(file, "jpg", 56, 56); //修改图片转换为jpg格式
        } catch (IOException e) {
            e.printStackTrace();
            throw new SystemException("文件上传失败：文件转存失败或文件io读写失败或文件格式转换失败");
        }
    }

    public void removeImageFile(String fileName) {
        //获取图片存储路径
        File file = new File("E:\\idea\\idea_project\\study\\luckdraw" + path + fileName);
        //删除文件
        if (!file.delete()) {
            throw new BusinessException("删除文件失败");
        }
        ;
    }

}







