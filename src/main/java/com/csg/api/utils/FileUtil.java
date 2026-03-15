package com.csg.api.utils;

import com.csg.api.support.exception.FailException;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.Objects;
import java.util.Random;

public class FileUtil {

    public static int ImageType = 0;
    public static int VideoType = 1;
    public static int ExcelType = 2;


    /**
     * @param dirPath  文件夹路径
     * @param file     文件
     * @param isEncode 是否对文件名加密
     */
    public static File upload(String dirPath, MultipartFile file, boolean isEncode) {
        File dirFile = new File(dirPath);
        if (!dirFile.exists()) {
            if (!dirFile.mkdirs()) throw new FailException(dirPath + "文件夹创建失败");
        }
        String path = dirFile.getAbsolutePath();
        String fileName = null;
        if (isEncode) {
            int index = Objects.requireNonNull(file.getOriginalFilename()).lastIndexOf(".");
            String prefix = Objects.requireNonNull(file.getOriginalFilename()).substring(index);
            fileName = path + File.separator + getRandomName() + prefix;
        } else {
            fileName = path + File.separator + file.getOriginalFilename();
        }
        File uploadFile = new File(fileName);
        try{
            file.transferTo(uploadFile);
        }catch (Exception e){
            throw new FailException(e.getMessage());
        }
        return uploadFile;
    }


    public static File upload(String dirPath, MultipartFile file, String fileName) {
        File dirFile = new File(dirPath);
        if (!dirFile.exists()) {
            if (!dirFile.mkdirs()) throw new FailException(dirPath + "文件夹创建失败");
        }
        String path = dirFile.getAbsolutePath()+ File.separator + fileName;
        File uploadFile = new File(path);
        try{
            file.transferTo(uploadFile);
        }catch (Exception e){
            throw new FailException(e.getMessage());
        }
        return uploadFile;
    }


    /**
     * 验证文件
     *
     * @param file     前端上传的文件
     * @param fileType 文件类型
     */
    public static boolean verifyFile(MultipartFile file, int fileType) {
        String contentType = file.getContentType();
        String fileName = file.getOriginalFilename();
        String prefix = null;
        switch (fileType) {
            case 0:
                prefix = MimeTypeUtil.getImageExtension(contentType);
                break;
            case 1:
                prefix = MimeTypeUtil.getVideoExtension(contentType);
            case 2:
                assert fileName != null;
                prefix = MimeTypeUtil.getExcelExtension(fileName);
                break;
        }
        return prefix != null;
    }

    /**
     * 验证文件
     *
     * @param fileName 文件名
     * @param fileType 文件类型
     */
    public static boolean verifyFile(String fileName, int fileType) {
        String prefix = null;
        switch (fileType) {
            case 0:
                prefix = MimeTypeUtil.getImageExtension(fileName);
                break;
            case 1:
                prefix = MimeTypeUtil.getVideoExtension(fileName);
                break;
            case 2:
                prefix = MimeTypeUtil.getVideoExtension(fileName);
                break;
        }
        return prefix != null;
    }

    /**
     * 删除文件
     *
     * @param dirPath  文件夹路径
     * @param fileName 文件名字
     */
    public static boolean delFile(String dirPath, String fileName) {
        File dirFile = new File(dirPath);
        if (!dirFile.exists()) {
            throw new FailException(String.format("%s文件夹不存在", dirPath));
        }
        String path = dirFile.getAbsolutePath() + File.separator + fileName;
        File file = new File(path);
        if (!file.exists()) {
            return true;
        }
        return file.delete();
    }

    public static String getRandomName() {
        long timestamp = System.currentTimeMillis();
        Random random = new Random();
        int num = random.nextInt(1000) + (int) timestamp;
        return DigestUtils.md5Hex(num + "");
    }

}
