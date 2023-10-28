package com.yq.shop.controller;

import com.yq.shop.common.RequirePermission;
import com.yq.shop.mapper.LogsMapper;
import com.yq.shop.pojo.Logs;
import com.yq.shop.service.UserAuthService;
import com.yq.shop.utils.Result;
import com.yq.shop.utils.logs.LogsLevel;
import com.yq.shop.utils.logs.LogsRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
@RestController
@RequestMapping("/logs")
public class LogsController {
    @Autowired
    private LogsMapper logsMapper;
    @Autowired
    private LogsRecord logsRecord;
    @Autowired
    private UserAuthService userAuthService;
    // 文件路径
    private static final String FILE_PATH_LOGIN = "E:\\Eclipse\\file_path\\login";
    private static final String FILE_PATH_SELECT = "E:\\Eclipse\\file_path\\select";
    private static final String FILE_PATH_DELETE = "E:\\Eclipse\\file_path\\delete";
    private static final String FILE_PATH_OPERATION = "E:\\Eclipse\\file_path\\operation";
    // 日志对象
    private final static Logger logger = LoggerFactory.getLogger(LogsController.class);


    /**
     * 日志导出文件
     *
     * @throws IOException
     */
    @GetMapping("/export/file")
    @RequirePermission(21L)
    public Result<String> exportFile(@RequestBody Logs logs) throws IOException {

        // 读取文件
        String FILE_PATH = getPathByLogLevel(logs);
        File file = new File(FILE_PATH);
        File fileName = new File(FILE_PATH + "//logs.txt");
        if (file.isFile()) {
            return Result.fail("该文件不合法");
        }
        if (!file.exists()) {
            // 创建文件夹
            file.mkdir();
            fileName.createNewFile();
        }
        FileWriter writer = new FileWriter(fileName,true);
        // 查询数据库
        List<Logs> logsList = logsMapper.selectLogs(logs);
        // 导出数据到文件
        for (Logs log : logsList) {
            writer.write(log.toString());
            writer.write("\n");
        }
        // 关闭资源
        writer.close();
        return Result.success("");
    }

    /**
     * 日志文件查询
     *
     * @throws IOException
     */
    @GetMapping("/query/file")
    @RequirePermission(22L)
    public Result<String> queryFile(@RequestBody Logs logs) throws IOException {
        // 读取文件
        String FILE_PATH = getPathByLogLevel(logs);
        File filename = new File(FILE_PATH + "//logs.txt");
        FileReader fr = new FileReader(filename);
        int len = -1;
        char[] buffer = new char[1024];
        StringBuffer sb = new StringBuffer();
        while ((len = fr.read(buffer)) != -1) {
            // System.out.print((char) len);
            sb.append(buffer);
        }

        return Result.success(sb);
    }


    /**
     * 根据log_level获取文件存储路径
     */
    public String getPathByLogLevel(Logs logs) {
        String FILE_PATH = "";
        switch (logs.getLogLevel()) {
            case LogsLevel.LOG_LEVEL_LOGIN:
                FILE_PATH = FILE_PATH_LOGIN;
                break;
            case LogsLevel.LOG_LEVEL_OPERATION:
                FILE_PATH = FILE_PATH_OPERATION;
                break;
            case LogsLevel.LOG_LEVEL_SELECT:
                FILE_PATH = FILE_PATH_SELECT;
                break;
            case LogsLevel.LOG_LEVEL_DELETE:
                FILE_PATH = FILE_PATH_DELETE;
                break;
        }
        return FILE_PATH;
    }
}
