package com.cntrust.securecore.utils;

import androidx.constraintlayout.widget.Constraints;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class fileService {
    public static boolean deleteDir(String str) {
        if (str == null) {
            throw new RuntimeException("入参为空");
        }
        File file = new File(str);
        if (!file.exists()) {
            throw new RuntimeException("路径不存在");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            file.delete();
            return true;
        }
        if (fileArrListFiles.length == 0) {
            file.delete();
            return true;
        }
        for (File file2 : fileArrListFiles) {
            if (!file2.isDirectory()) {
                PHlog.d(Constraints.TAG, file2.getPath());
                if (!file2.delete()) {
                    PHlog.d(Constraints.TAG, "deleteDir:  删除文件失败 ：");
                }
            } else if (!deleteDir(file2.getAbsolutePath())) {
                PHlog.d(Constraints.TAG, file2.getPath() + "deleteDir:  删除目录失败 ：");
            }
        }
        file.delete();
        return true;
    }
}
