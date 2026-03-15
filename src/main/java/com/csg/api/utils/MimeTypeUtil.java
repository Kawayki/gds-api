package com.csg.api.utils;

public class MimeTypeUtil {
    public static final String[] IMAGE_EXTENSION = {"bmp", "gif", "jpg", "jpeg", "png"};

    public static final String[] FLASH_EXTENSION = {"swf", "flv"};

    public static final String[] MEDIA_EXTENSION = {"swf", "flv", "mp3", "wav", "wma", "wmv", "mid", "avi", "mpg", "asf", "rm", "rmvb"};

    public static final String[] VIDEO_EXTENSION = {"mp4", "avi", "rmvb"};

    public static final String[] EXCEL_EXTENSION = {"xls", "xlsx"};






    public static final String[] DEFAULT_ALLOWED_EXTENSION = {
            // 图片
            "bmp", "gif", "jpg", "jpeg", "png",
            // word excel powerpoint
            "doc", "docx", "xls", "xlsx", "ppt", "pptx", "html", "htm", "txt",
            // 压缩文件
            "rar", "zip", "gz", "bz2",
            // 视频格式
            "mp4", "avi", "rmvb",
            // pdf
            "pdf"};

    public static String getImageExtension(String contentType) {
        String prefix = null;
        if (contentType == null) {
            return null;
        }
        for (String img : IMAGE_EXTENSION) {
            if(img.equals(contentType)){
                prefix = contentType;
                break;
            }
            if(contentType.equals("image/"+img)){
                prefix = img;
                break;
            }
        }
        return prefix;
    }



    public static String getVideoExtension(String contentType) {
        String prefix = null;
        if (contentType == null) {
            return null;
        }
        for (String video : VIDEO_EXTENSION) {
            if(video.equals(contentType)){
                prefix = contentType;
                break;
            }
            if(contentType.equals("video/"+video)){
                prefix = video;
                break;
            }
        }
        return prefix;
    }

    public static String getExcelExtension(String fileName) {
        String suffix = fileName.substring(fileName.lastIndexOf(".")+1);
        for(String excelType:EXCEL_EXTENSION){
            if(excelType.equals(suffix)){
                return suffix;
            }
        }
        return null;
    }
}
