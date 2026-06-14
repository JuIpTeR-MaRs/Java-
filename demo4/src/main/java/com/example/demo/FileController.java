package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@RestController//标注该类为控制器类

public class FileController {
    @RequestMapping("/upload")
    public void fileUpload(MultipartFile[] files){
        for (MultipartFile file : files) {
            String fileName=file.getOriginalFilename();//获取文件名
            boolean b = fileName == UUID.randomUUID() + fileName;
            String dirPath="D:/Maven/upload";//设置上传路径
            File filepath =new File(dirPath);
            if(!filepath.exists()){
                filepath.mkdirs();
            }
            try{
                file.transferTo(new File(filepath.getCanonicalFile()+"/"+fileName));
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }    
}

