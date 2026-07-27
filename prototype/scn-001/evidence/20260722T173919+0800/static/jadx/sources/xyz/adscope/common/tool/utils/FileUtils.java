package xyz.adscope.common.tool.utils;

import android.content.Context;
import android.os.Environment;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FileUtils {
    private static List<File> a(File file, List<File> list) {
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                a(file2, list);
            } else {
                list.add(file2);
            }
        }
        return list;
    }

    public static void deleteOldFiles(Context context) {
        File[] fileArrListFiles;
        try {
            File resourceCacheDirectory = getResourceCacheDirectory(context);
            if (!resourceCacheDirectory.exists() || (fileArrListFiles = resourceCacheDirectory.listFiles()) == null) {
                return;
            }
            long jA = a(fileArrListFiles);
            if (jA > 524288000) {
                a(fileArrListFiles, new Date(System.currentTimeMillis() - 604800000));
                fileArrListFiles = resourceCacheDirectory.listFiles();
                jA = a(fileArrListFiles);
            }
            int i = 1;
            while (jA > 262144000) {
                a(fileArrListFiles, new Date(System.currentTimeMillis() - ((long) (((((7 / ((int) Math.pow(2.0d, i - 1))) * 24) * 60) * 60) * 1000))));
                fileArrListFiles = resourceCacheDirectory.listFiles();
                jA = a(fileArrListFiles);
                i++;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static File getAppRootPath(Context context) {
        return context.getFilesDir();
    }

    public static File getExternalFileDirectory(Context context) {
        if (context == null) {
            return null;
        }
        try {
            File externalFilesDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalFilesDir(null) : null;
            return externalFilesDir == null ? context.getFilesDir() : externalFilesDir;
        } catch (Exception unused) {
            return context.getFilesDir();
        }
    }

    public static List<File> getFileList(String str) {
        File file = new File(str);
        if (file.exists()) {
            return a(file, new ArrayList());
        }
        return null;
    }

    public static File getResourceCacheDirectory(Context context) {
        File file = new File(context.getCacheDir().getPath() + "/asnp/material/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static String readFileContent(File file) {
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        if (!file.exists()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            fileInputStream = new FileInputStream(file);
            bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
            return sb.toString();
        }
        fileInputStream.close();
        return sb.toString();
    }

    public static boolean sdCardIsAvailable() {
        if (Environment.getExternalStorageState().equals("mounted")) {
            return new File(Environment.getExternalStorageDirectory().getAbsolutePath()).canWrite();
        }
        return false;
    }

    private static long a(File[] fileArr) {
        long length = 0;
        for (File file : fileArr) {
            if (file.isFile()) {
                length += file.length();
            }
        }
        return length;
    }

    private static void a(File[] fileArr, Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        for (File file : fileArr) {
            if (file.isFile()) {
                try {
                    if (simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(file.lastModified()))).before(date)) {
                        file.delete();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
