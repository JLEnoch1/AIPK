package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.m$1, reason: invalid class name */
    static class AnonymousClass1 implements Comparator<File> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            long jLastModified = file2.lastModified() - file.lastModified();
            if (jLastModified == 0) {
                return 0;
            }
            return jLastModified < 0 ? -1 : 1;
        }
    }

    private static final class j implements Comparator<File> {
        private j() {
        }

        /* synthetic */ j(AnonymousClass1 anonymousClass1) {
            this();
        }

        private int j(long j, long j2) {
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return j(file.lastModified(), file2.lastModified());
        }
    }

    private static String cw(Context context) {
        File fileXt;
        if (context == null || (fileXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context)) == null) {
            return null;
        }
        return fileXt.getPath();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File j(Context context, boolean z, String str, String str2) {
        String strConcat;
        String str3;
        String strXt = xt(context);
        if (z) {
            strConcat = j(context) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str;
        } else {
            strConcat = HXBridgeUtil.SPLIT_MARK.concat(String.valueOf(str));
        }
        if (strXt != null) {
            String str4 = File.separator;
            if (strXt.endsWith(str4)) {
                str3 = "";
            } else {
                str3 = strXt + str4;
            }
        }
        String str5 = str3 + strConcat;
        File file = new File(str5);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str5, str2);
    }

    private static void m(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException("Error recreate zero-size file ".concat(String.valueOf(file)));
        }
    }

    public static byte[] r(File file) {
        FileInputStream fileInputStream;
        if (file != null && file.isFile() && file.exists() && file.canRead() && file.length() > 0) {
            try {
                Long lValueOf = Long.valueOf(file.length());
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[lValueOf.intValue()];
                    if (fileInputStream.read(bArr) == lValueOf.longValue()) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused) {
                        }
                        return bArr;
                    }
                } catch (Throwable unused2) {
                    if (fileInputStream != null) {
                    }
                    return null;
                }
            } catch (Throwable unused3) {
                fileInputStream = null;
            }
            try {
                fileInputStream.close();
            } catch (Throwable unused4) {
            }
        }
        return null;
    }

    private static void up(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        long length = file.length();
        if (length == 0) {
            m(file);
            return;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "rwd");
            long j2 = length - 1;
            try {
                randomAccessFile.seek(j2);
                byte b2 = randomAccessFile.readByte();
                randomAccessFile.seek(j2);
                randomAccessFile.write(b2);
                randomAccessFile.close();
            } catch (Throwable unused) {
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            }
        } catch (Throwable unused2) {
            randomAccessFile = null;
        }
    }

    public static File xt(Context context, boolean z, String str, String str2) {
        String strCw = cw(context);
        if (z) {
            str = j(context) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str;
        }
        if (strCw != null) {
            String str3 = File.separator;
            if (!strCw.endsWith(str3)) {
                strCw = strCw + str3;
            }
        }
        String str4 = strCw + str;
        File file = new File(str4);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str4, str2);
    }

    public static void cw(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            try {
                file.delete();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    cw(file2);
                } else {
                    try {
                        file2.delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
        try {
            file.delete();
        } catch (Throwable unused3) {
        }
    }

    public static File xt(Context context, boolean z, String str) {
        String absolutePath = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context).getAbsolutePath();
        if (z) {
            str = j(context) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str;
        }
        if (absolutePath != null) {
            String str2 = File.separator;
            if (!absolutePath.endsWith(str2)) {
                absolutePath = absolutePath + str2;
            }
        }
        File file = new File(absolutePath + str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File j(Context context, boolean z, String str) {
        String str2;
        String strXt = xt(context);
        if (z) {
            str = j(context) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str;
        }
        if (strXt != null) {
            String str3 = File.separator;
            if (strXt.endsWith(str3)) {
                str2 = "";
            } else {
                str2 = strXt + str3;
            }
        }
        File file = new File(str2 + str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String xt(Context context) {
        File fileCw;
        if (context == null) {
            return null;
        }
        boolean z = false;
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                if (!Environment.isExternalStorageRemovable()) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        if (z) {
            try {
                fileCw = com.bytedance.sdk.openadsdk.api.plugin.xt.cw(context);
            } catch (Throwable unused) {
                fileCw = null;
            }
        } else {
            fileCw = null;
        }
        if (fileCw == null) {
            try {
                fileCw = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context);
            } catch (Throwable unused2) {
            }
        }
        if (fileCw == null) {
            return null;
        }
        return fileCw.getPath();
    }

    public static List<File> j(File file) {
        LinkedList linkedList = new LinkedList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return linkedList;
        }
        List<File> listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new j(null));
        return listAsList;
    }

    public static String j(Context context) {
        String strJ = w.j(context);
        return (TextUtils.isEmpty(strJ) || !strJ.contains(Constants.COLON_SEPARATOR)) ? strJ : strJ.replace(Constants.COLON_SEPARATOR, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
    }

    public static void xt(File file) throws IOException {
        if (file.exists()) {
            vl.r("splashLoadAd", "update file modify time");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (file.setLastModified(jCurrentTimeMillis)) {
                return;
            }
            up(file);
            if (file.lastModified() < jCurrentTimeMillis) {
                vl.xt("Files", "Last modified date " + new Date(file.lastModified()) + " is not set for file " + file.getAbsolutePath());
            }
        }
    }
}
