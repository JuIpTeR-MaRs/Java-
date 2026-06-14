package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@RestController
public class fileControl {
    //设置url映射关系
    @RequestMapping("/fileUpload")
    public String fileUpload(MultipartFile[] files){
        // 先检查文件数组是否为空
        if (files == null) {
            return "未接收到文件";
        }

        // 检查文件数组长度
        if (files.length == 0) {
            return "未选择任何文件";
        }

        // 遍历处理每个文件
        for (MultipartFile file : files) {
            // 检查单个文件是否为空
            if (file == null || file.isEmpty()) {
                continue; // 跳过空文件
            }

            //解析保存文件
            //1.获取文件名称
            String filename = file.getOriginalFilename();
            //防止重复上传覆盖掉同名文件
            filename = UUID.randomUUID() + filename;
            //文件保存路径
            String dirPath = "src/main/resources/backend/upLoad";
            //路径可能不存在，不存在创建
            File filepath = new File(dirPath);
            if (!filepath.exists()) {
                //如果当前路径不存在则创建
                filepath.mkdirs();
            }
            //保存本地
            try{
                file.transferTo(new File(filepath.getCanonicalFile()+"/"+filename));
            }catch (Exception e){
                e.printStackTrace();
                return "文件上传失败: " + e.getMessage();
            }
        }
        return "上传成功";
    }
}

