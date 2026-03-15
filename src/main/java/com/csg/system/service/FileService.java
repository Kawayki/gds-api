package com.csg.system.service;


import com.csg.api.support.exception.FailException;
import com.csg.api.utils.FileUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Service
public class FileService {


    public File uploadAvatar(String filePath, MultipartFile file) {
        if (!FileUtil.verifyFile(file, FileUtil.ImageType)) {
            throw new FailException("上传文件非图片类型");
        }
        return FileUtil.upload(filePath, file, true);
    }

    public File uploadLogo(String filePath, MultipartFile file) {
        if (!FileUtil.verifyFile(file, FileUtil.ImageType)) {
            throw new FailException("上传文件非图片类型");
        }
        File dir = new File(filePath);
        if (!dir.exists()) {
            throw new FailException("文件夹不存在");
        }
        return FileUtil.upload(filePath, file, "logo.png");
    }

    public boolean delAvatar(String filePath, String name) {
        return FileUtil.delFile(filePath, name);
    }

}
