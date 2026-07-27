package com.baidu.liantian.g;

import android.annotation.SuppressLint;
import android.content.Context;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.mapapi.http.HttpClient;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f3954a = {"java.lang.UnsatisfiedLinkError"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f3955b = {"space left"};

    public static String a(Context context, String str, String str2) {
        try {
            char c2 = str.contains(f3954a[0]) ? (char) 1 : str.contains(f3955b[0]) ? (char) 2 : (char) 0;
            if (c2 != 1) {
                return c2 != 2 ? str : a(context, str);
            }
            ApkInfo apkInfoD = com.baidu.liantian.core.f.a().d(str2);
            String str3 = apkInfoD.libPath;
            String str4 = str + "\r\n{libpath=" + apkInfoD.libPath + "}";
            for (String str5 : str3.split(Constants.COLON_SEPARATOR)) {
                if (str5.startsWith("/data/data/")) {
                    File file = new File(str5);
                    if (!file.exists()) {
                        str4 = str4 + "\r\nsubLibPathFile " + str5 + " not exists";
                    } else if (file.isDirectory()) {
                        for (File file2 : file.listFiles()) {
                            str4 = str4 + "\r\n{" + file2.getAbsolutePath() + Constants.COLON_SEPARATOR + q.a(file2) + "}\r\n";
                        }
                    } else {
                        str4 = str4 + "\r\nsubLibPathFile " + str5 + " not a dir";
                    }
                }
            }
            return str4;
        } catch (Throwable unused) {
            e.a();
            return str;
        }
    }

    @SuppressLint({"NewApi"})
    private static String a(Context context, String str) {
        try {
            File filesDir = context.getFilesDir();
            long freeSpace = filesDir.getFreeSpace();
            String str2 = ((str + "\r\nFreeSpace=" + freeSpace) + "  TotalSpace=" + filesDir.getTotalSpace()) + "  UsableSpace=" + filesDir.getUsableSpace();
            JSONArray jSONArray = new JSONArray();
            long jA = 0;
            for (File file : filesDir.listFiles()) {
                if (file.isDirectory() && file.getName().startsWith(".")) {
                    jA += a(file, jSONArray);
                }
            }
            return ((str2 + HttpClient.NEWLINE) + jSONArray.toString()) + "\r\nAllFileSize=" + jA;
        } catch (Throwable unused) {
            return str;
        }
    }

    private static long a(File file, JSONArray jSONArray) throws JSONException {
        long length;
        long j = 0;
        if (file != null && jSONArray != null && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    length = a(file2, jSONArray);
                } else if (file2.exists()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(FileAttachment.KEY_PATH, file2.getAbsolutePath());
                    jSONObject.put("size", file2.length());
                    jSONArray.put(jSONObject);
                    length = file2.length();
                }
                j += length;
            }
        }
        return j;
    }
}
