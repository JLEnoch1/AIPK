package com.bykv.vk.component.ttvideo.utils;

import android.os.Build;
import com.bytedance.sdk.component.utils.vl;
import java.io.BufferedReader;
import java.io.FileReader;

/* JADX INFO: loaded from: classes2.dex */
public class VersionInfo {
    private static String[] mVersion;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0063 A[Catch: all -> 0x0067, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0067, blocks: (B:9:0x002c, B:13:0x0034, B:39:0x0063, B:29:0x0051, B:8:0x0029, B:24:0x0047), top: B:57:0x000e, inners: #0, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] getVersion() {
        FileReader fileReader;
        if (mVersion == null) {
            String[] strArr = {"null", "null", "null", "null"};
            BufferedReader bufferedReader = null;
            try {
                try {
                    fileReader = new FileReader("/proc/version");
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader, 8192);
                        try {
                            strArr[0] = bufferedReader2.readLine().split("\\s+")[2];
                            try {
                                bufferedReader2.close();
                                fileReader.close();
                            } catch (Throwable th) {
                                try {
                                    vl.j(th);
                                    fileReader.close();
                                } finally {
                                    try {
                                        fileReader.close();
                                    } catch (Throwable th2) {
                                        vl.j(th2);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        vl.j(th3);
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                    } catch (Throwable th4) {
                                        if (fileReader != null) {
                                        }
                                        throw th4;
                                    }
                                }
                            } else if (fileReader != null) {
                            }
                            return mVersion;
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    fileReader = null;
                }
            } catch (Throwable th5) {
                vl.j(th5);
            }
            strArr[1] = Build.VERSION.RELEASE;
            strArr[2] = Build.MODEL;
            strArr[3] = Build.DISPLAY;
            mVersion = strArr;
        }
        return mVersion;
    }
}
